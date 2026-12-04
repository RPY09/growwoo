package com.growwoo.controller;

import com.growwoo.entity.CandidateResume;
import com.growwoo.service.ResumeService;

import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

import org.springframework.security.core.Authentication;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/candidate")
public class ResumeController {

    private final ResumeService resumeService;

    public ResumeController(ResumeService resumeService) {
        this.resumeService = resumeService;
    }

    // Upload or replace resume

    @PostMapping(
            value = "/resume",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public ResponseEntity<?> uploadResume(
            @RequestParam("file") MultipartFile file,
            Authentication authentication
    ) {

        CandidateResume resume =
                resumeService.uploadResume(
                        authentication.getName(),
                        file
                );

        return ResponseEntity.ok(
                Map.of(
                        "message",
                        "Resume uploaded successfully",
                        "resume",
                        toResponse(resume)
                )
        );
    }

    // Retrieve resume metadata

    @GetMapping("/resume")
    public ResponseEntity<?> getResume(
            Authentication authentication
    ) {

        CandidateResume resume =
                resumeService.getResume(
                        authentication.getName()
                );

        return ResponseEntity.ok()
                .header(HttpHeaders.CACHE_CONTROL, "no-store")
                .body(toResponse(resume));
    }

    // Download resume file

    @GetMapping("/resume/download")
    public ResponseEntity<byte[]> downloadResume(
            Authentication authentication
    ) {

        ResumeService.ResumeDownload download =
                resumeService.downloadResume(
                        authentication.getName()
                );

        String contentDisposition =
                ContentDisposition.attachment()
                        .filename(
                                download.fileName(),
                                StandardCharsets.UTF_8
                        )
                        .build()
                        .toString();

        return ResponseEntity.ok()
                .contentType(
                        MediaType.parseMediaType(
                                download.contentType()
                        )
                )
                .contentLength(
                        download.content().length
                )
                .header(
                        HttpHeaders.CONTENT_DISPOSITION,
                        contentDisposition
                )
                .header(
                        HttpHeaders.CACHE_CONTROL,
                        "no-store"
                )
                .header(
                        "X-Content-Type-Options",
                        "nosniff"
                )
                .body(download.content());
    }

    // Delete resume

    @DeleteMapping("/resume")
    public ResponseEntity<?> deleteResume(
            Authentication authentication
    ) {

        resumeService.deleteResume(
                authentication.getName()
        );

        return ResponseEntity.ok(
                Map.of(
                        "message",
                        "Resume deleted successfully"
                )
        );
    }

    // Convert entity into response DTO

    private ResumeResponse toResponse(
            CandidateResume resume
    ) {

        return new ResumeResponse(
                resume.getId(),
                resume.getOriginalFileName(),
                resume.getContentType(),
                resume.getFileSize(),
                resume.getUploadedAt()
        );
    }

    // Resume Response DTO

    public record ResumeResponse(
            Long id,
            String originalFileName,
            String contentType,
            Long fileSize,
            LocalDateTime uploadedAt
    ) {
    }
}