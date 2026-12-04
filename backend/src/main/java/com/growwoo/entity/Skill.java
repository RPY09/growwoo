package com.growwoo.entity;

import jakarta.persistence.*;

@Entity
@Table(
    name = "skills",
    uniqueConstraints = @UniqueConstraint(
        columnNames = {
            "candidate_profile_id",
            "category",
            "skill_name"
        }
    )
)
public class Skill {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
        name = "candidate_profile_id",
        nullable = false
    )
    private CandidateProfile candidateProfile;

    // Skill Name
    @Column(name = "skill_name", nullable = false)
    private String skillName;

    // Skill Category
    @Column(nullable = false)
    private String category;

    // Proficiency Level
    private String proficiency;

    // Where the Skill Was Used
    private String whereUsed;

    // How Recently the Skill Was Used
    private String recency;

    // Supporting Project or Experience (Optional)
    @Column(columnDefinition = "TEXT")
    private String supportingProjectOrExperience;

    public Skill() {
    }

    public Long getId() {
        return id;
    }

    public CandidateProfile getCandidateProfile() {
        return candidateProfile;
    }

    public void setCandidateProfile(
            CandidateProfile candidateProfile) {

        this.candidateProfile = candidateProfile;
    }

    public String getSkillName() {
        return skillName;
    }

    public void setSkillName(String skillName) {
        this.skillName = skillName;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getProficiency() {
        return proficiency;
    }

    public void setProficiency(String proficiency) {
        this.proficiency = proficiency;
    }

    public String getWhereUsed() {
        return whereUsed;
    }

    public void setWhereUsed(String whereUsed) {
        this.whereUsed = whereUsed;
    }

    public String getRecency() {
        return recency;
    }

    public void setRecency(String recency) {
        this.recency = recency;
    }

    public String getSupportingProjectOrExperience() {
        return supportingProjectOrExperience;
    }

    public void setSupportingProjectOrExperience(
            String supportingProjectOrExperience) {

        this.supportingProjectOrExperience =
                supportingProjectOrExperience;
    }
}