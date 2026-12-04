package com.growwoo.service;

import com.growwoo.entity.CandidateProfile;
import com.growwoo.entity.CandidateResume;
import com.growwoo.entity.User;
import com.growwoo.repository.CandidateProfileRepository;
import com.growwoo.repository.CandidateResumeRepository;
import com.growwoo.repository.UserRepository;

import jakarta.annotation.PostConstruct;
import jakarta.persistence.EntityManager;
import jakarta.persistence.LockModeType;

import org.apache.tika.Tika;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.support.TransactionSynchronization;
import org.springframework.transaction.support.TransactionSynchronizationManager;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;

@Service
public class ResumeService {

    private static final Logger logger =
            LoggerFactory.getLogger(ResumeService.class);

    private static final long MAX_FILE_SIZE =
            5L * 1024 * 1024;

    private static final Map<String, String> ALLOWED_TYPES =
            Map.of(
                    "pdf", "application/pdf",
                    "doc", "application/msword",
                    "docx",
                    "application/vnd.openxmlformats-officedocument.wordprocessingml.document"
            );

    private final CandidateResumeRepository resumeRepository;
    private final CandidateProfileRepository candidateProfileRepository;
    private final UserRepository userRepository;
    private final EntityManager entityManager;

    private final Tika tika = new Tika();

    private final Path storageDirectory;

    public ResumeService(
            CandidateResumeRepository resumeRepository,
            CandidateProfileRepository candidateProfileRepository,
            UserRepository userRepository,
            EntityManager entityManager,
            @Value("${app.resume.upload-dir}") String uploadDirectory
    ) {
        this.resumeRepository = resumeRepository;
        this.candidateProfileRepository =
                candidateProfileRepository;
        this.userRepository = userRepository;
        this.entityManager = entityManager;

        this.storageDirectory = Paths.get(uploadDirectory)
                .toAbsolutePath()
                .normalize();
    }

    // Create storage directory

    @PostConstruct
    public void initializeStorage() {

        try {
            Files.createDirectories(storageDirectory);

            if (!Files.isDirectory(storageDirectory)
                    || !Files.isWritable(storageDirectory)) {

                throw new IllegalStateException(
                        "Resume storage directory is not writable"
                );
            }

        } catch (IOException exception) {

            throw new IllegalStateException(
                    "Could not initialize resume storage",
                    exception
            );
        }
    }

    // Upload or replace resume

    @Transactional
    public CandidateResume uploadResume(
            String email,
            MultipartFile file
    ) {

        CandidateProfile profile =
                getCandidateProfile(email);

        entityManager.lock(
                profile,
                LockModeType.PESSIMISTIC_WRITE
        );

        validateFile(file);

        String originalFileName =
                getSafeFileName(file.getOriginalFilename());

        String extension =
                getExtension(originalFileName);

        String contentType =
                detectContentType(file);

        String expectedContentType =
                ALLOWED_TYPES.get(extension);

        if (!expectedContentType.equals(contentType)) {

            throw new ResponseStatusException(
                    HttpStatus.UNSUPPORTED_MEDIA_TYPE,
                    "File content does not match its extension"
            );
        }

        CandidateResume resume =
                resumeRepository
                        .findByCandidateProfileId(profile.getId())
                        .orElseGet(CandidateResume::new);

        String oldStorageKey = resume.getStorageKey();

        String newStorageKey =
                UUID.randomUUID() + "." + extension;

        Path destination = resolveStoragePath(newStorageKey);

        try (InputStream inputStream = file.getInputStream()) {

            Files.copy(inputStream, destination);

        } catch (IOException exception) {

            deleteStoredFile(newStorageKey);

            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "Could not store resume",
                    exception
            );
        }

        // Clean up the appropriate file after transaction completion

        TransactionSynchronizationManager.registerSynchronization(
                new TransactionSynchronization() {

                    @Override
                    public void afterCompletion(int status) {

                        if (status == STATUS_COMMITTED) {

                            if (oldStorageKey != null) {
                                deleteStoredFile(oldStorageKey);
                            }

                        } else if (status == STATUS_ROLLED_BACK) {

                            deleteStoredFile(newStorageKey);

                        } else {

                            logger.warn(
                                    "Unknown resume transaction outcome; "
                                            + "manual storage reconciliation required"
                            );
                        }
                    }
                }
        );

        resume.setCandidateProfile(profile);
        resume.setOriginalFileName(originalFileName);
        resume.setContentType(contentType);
        resume.setFileSize(file.getSize());
        resume.setStorageKey(newStorageKey);

        return resumeRepository.saveAndFlush(resume);
    }

    // Retrieve resume metadata

    @Transactional(readOnly = true)
    public CandidateResume getResume(String email) {

        CandidateProfile profile =
                getCandidateProfile(email);

        return resumeRepository
                .findByCandidateProfileId(profile.getId())
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Resume not found"
                        )
                );
    }

    // Retrieve resume file for download

    @Transactional
    public ResumeDownload downloadResume(String email) {

        CandidateProfile profile =
                getCandidateProfile(email);

        entityManager.lock(
                profile,
                LockModeType.PESSIMISTIC_READ
        );

        CandidateResume resume =
                resumeRepository
                        .findByCandidateProfileId(profile.getId())
                        .orElseThrow(() ->
                                new ResponseStatusException(
                                        HttpStatus.NOT_FOUND,
                                        "Resume not found"
                                )
                        );

        Path filePath =
                resolveStoragePath(resume.getStorageKey());

        if (!Files.isRegularFile(
                filePath,
                java.nio.file.LinkOption.NOFOLLOW_LINKS
        )) {

            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Resume file not found"
            );
        }

        try (InputStream inputStream =
                     Files.newInputStream(filePath)) {

            byte[] content = inputStream.readNBytes(
                    (int) MAX_FILE_SIZE + 1
            );

            if (content.length > MAX_FILE_SIZE) {

                throw new ResponseStatusException(
                        HttpStatus.INTERNAL_SERVER_ERROR,
                        "Stored resume exceeds permitted size"
                );
            }

            return new ResumeDownload(
                    resume.getOriginalFileName(),
                    resume.getContentType(),
                    content
            );

        } catch (IOException exception) {

            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "Could not read resume file",
                    exception
            );
        }
    }

    // Delete resume

    @Transactional
    public void deleteResume(String email) {

        CandidateProfile profile =
                getCandidateProfile(email);

        entityManager.lock(
                profile,
                LockModeType.PESSIMISTIC_WRITE
        );

        CandidateResume resume =
                resumeRepository
                        .findByCandidateProfileId(profile.getId())
                        .orElseThrow(() ->
                                new ResponseStatusException(
                                        HttpStatus.NOT_FOUND,
                                        "Resume not found"
                                )
                        );

        String storageKey = resume.getStorageKey();

        resumeRepository.delete(resume);

        // Delete the physical file only after database commit

        TransactionSynchronizationManager.registerSynchronization(
                new TransactionSynchronization() {

                    @Override
                    public void afterCommit() {
                        deleteStoredFile(storageKey);
                    }
                }
        );
    }

    // Validate uploaded file

    private void validateFile(MultipartFile file) {

        if (file == null || file.isEmpty()) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Resume file is required"
            );
        }

        if (file.getSize() > MAX_FILE_SIZE) {

            throw new ResponseStatusException(
                    HttpStatus.PAYLOAD_TOO_LARGE,
                    "Resume file must not exceed 5 MB"
            );
        }

        String fileName =
                getSafeFileName(file.getOriginalFilename());

        String extension = getExtension(fileName);

        if (!ALLOWED_TYPES.containsKey(extension)) {

            throw new ResponseStatusException(
                    HttpStatus.UNSUPPORTED_MEDIA_TYPE,
                    "Only PDF, DOC and DOCX files are allowed"
            );
        }
    }

    // Detect actual file content using Apache Tika

    private String detectContentType(MultipartFile file) {

        try (InputStream inputStream = file.getInputStream()) {

            return tika.detect(inputStream);

        } catch (IOException | RuntimeException exception) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Could not validate resume file",
                    exception
            );
        }
    }

    // Sanitize original filename

    private String getSafeFileName(String originalFileName) {

        if (originalFileName == null
                || originalFileName.isBlank()) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Invalid resume filename"
            );
        }

        String normalized =
                originalFileName.replace('\\', '/');

        String fileName = normalized.substring(
                normalized.lastIndexOf('/') + 1
        ).trim();

        if (fileName.isBlank()
                || fileName.length() > 255
                || fileName.equals(".")
                || fileName.equals("..")
                || fileName.chars().anyMatch(
                        Character::isISOControl
                )) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Invalid resume filename"
            );
        }

        return fileName;
    }

    // Extract file extension

    private String getExtension(String fileName) {

        int dotIndex = fileName.lastIndexOf('.');

        if (dotIndex <= 0
                || dotIndex == fileName.length() - 1) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Resume file extension is required"
            );
        }

        return fileName.substring(dotIndex + 1)
                .toLowerCase(Locale.ROOT);
    }

    // Resolve private storage path

    private Path resolveStoragePath(String storageKey) {

        if (storageKey == null
                || !storageKey.matches(
                        "[a-f0-9]{8}-[a-f0-9]{4}-[a-f0-9]{4}-"
                                + "[a-f0-9]{4}-[a-f0-9]{12}\\.(pdf|doc|docx)"
                )) {

            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "Invalid resume storage key"
            );
        }

        Path filePath = storageDirectory
                .resolve(storageKey)
                .normalize();

        if (!filePath.startsWith(storageDirectory)) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Invalid resume storage path"
            );
        }

        return filePath;
    }

    // Delete physical file

    private void deleteStoredFile(String storageKey) {

        try {

            Files.deleteIfExists(
                    resolveStoragePath(storageKey)
            );

        } catch (IOException | RuntimeException exception) {

            logger.error(
                    "Could not delete stored resume: {}",
                    storageKey,
                    exception
            );
        }
    }

    // Retrieve authenticated candidate profile

    private CandidateProfile getCandidateProfile(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "User not found"
                        )
                );

        return candidateProfileRepository
                .findByUserId(user.getId())
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Candidate profile not found"
                        )
                );
    }

    // Download response data

    public record ResumeDownload(
            String fileName,
            String contentType,
            byte[] content
    ) {
    }
}