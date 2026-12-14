package com.devconnect.DevConnect.dto.project;

import com.devconnect.DevConnect.dto.developer.DeveloperSummaryResponseDTO;

import java.time.LocalDateTime;
import java.util.List;

public class ProjectResponseDTO {

    private Long projectId;
    private String projectTitle;
    private String description;
    private List<String> techStack;
    private DeveloperSummaryResponseDTO owner;
    private List<ProjectMemberResponseDTO> members;
    private String githubUrl;
    private LocalDateTime createdAt;

    public ProjectResponseDTO() {}

    public Long getProjectId() {
        return projectId;
    }

    public void setProjectId(Long projectId) {
        this.projectId = projectId;
    }

    public String getProjectTitle() {
        return projectTitle;
    }

    public void setProjectTitle(String projectTitle) {
        this.projectTitle = projectTitle;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<String> getTechStack() {
        return techStack;
    }

    public void setTechStack(List<String> techStack) {
        this.techStack = techStack;
    }

    public DeveloperSummaryResponseDTO getOwner() {
        return owner;
    }

    public void setOwner(DeveloperSummaryResponseDTO owner) {
        this.owner = owner;
    }

    public List<ProjectMemberResponseDTO> getMembers() {
        return members;
    }

    public void setMembers(List<ProjectMemberResponseDTO> members) {
        this.members = members;
    }

    public String getGithubUrl() {
        return githubUrl;
    }

    public void setGithubUrl(String githubUrl) {
        this.githubUrl = githubUrl;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
