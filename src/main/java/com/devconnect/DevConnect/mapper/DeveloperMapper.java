package com.devconnect.DevConnect.mapper;

import com.devconnect.DevConnect.dto.developer.CreateDeveloperRequestDTO;
import com.devconnect.DevConnect.dto.developer.DeveloperResponseDTO;
import com.devconnect.DevConnect.dto.developer.DeveloperSummaryResponseDTO;
import com.devconnect.DevConnect.dto.developer.PatchDeveloperRequestDTO;
import com.devconnect.DevConnect.dto.developer.UpdateDeveloperRequestDTO;
import com.devconnect.DevConnect.model.Developer;
import com.devconnect.DevConnect.model.Skill;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DeveloperMapper {

    public Developer toEntity(CreateDeveloperRequestDTO request, List<Skill> resolvedSkills) {
        Developer developer = new Developer();
        developer.setName(request.getName());
        developer.setPhoneNumber(request.getPhoneNumber());
        developer.setEmail(request.getEmail());
        developer.setBio(request.getBio());
        developer.setYearsOfExperience(request.getYearsOfExperience());
        developer.setGitHubURL(request.getGithubUrl());
        developer.setLinkedInURL(request.getLinkedInUrl());
        developer.setSkills(resolvedSkills);
        return developer;
    }

    public void applyFullUpdate(Developer developer, UpdateDeveloperRequestDTO request, List<Skill> resolvedSkills) {
        developer.setName(request.getName());
        developer.setPhoneNumber(request.getPhoneNumber());
        developer.setEmail(request.getEmail());
        developer.setBio(request.getBio());
        developer.setYearsOfExperience(request.getYearsOfExperience());
        developer.setGitHubURL(request.getGithubUrl());
        developer.setLinkedInURL(request.getLinkedInUrl());
        developer.setSkills(resolvedSkills);
    }

    public void applyPartialUpdate(Developer developer, PatchDeveloperRequestDTO request, List<Skill> resolvedSkills) {
        if (request.getName() != null) {
            developer.setName(request.getName());
        }
        if (request.getPhoneNumber() != null) {
            developer.setPhoneNumber(request.getPhoneNumber());
        }
        if (request.getEmail() != null) {
            developer.setEmail(request.getEmail());
        }
        if (request.getBio() != null) {
            developer.setBio(request.getBio());
        }
        if (request.getYearsOfExperience() != null) {
            developer.setYearsOfExperience(request.getYearsOfExperience());
        }
        if (request.getGithubUrl() != null) {
            developer.setGitHubURL(request.getGithubUrl());
        }
        if (request.getLinkedInUrl() != null) {
            developer.setLinkedInURL(request.getLinkedInUrl());
        }
        if (resolvedSkills != null) {
            developer.setSkills(resolvedSkills);
        }
    }

    public DeveloperResponseDTO toResponse(Developer developer) {
        return DeveloperResponseDTO.from(developer);
    }

    public DeveloperSummaryResponseDTO toSummary(Developer developer) {
        if (developer == null) {
            return null;
        }
        return new DeveloperSummaryResponseDTO(developer.getDeveloperId(), developer.getName(), developer.getEmail());
    }
}
