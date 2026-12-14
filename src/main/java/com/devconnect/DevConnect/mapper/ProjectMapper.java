package com.devconnect.DevConnect.mapper;

import com.devconnect.DevConnect.dto.project.CreateProjectRequestDTO;
import com.devconnect.DevConnect.dto.project.PatchProjectRequestDTO;
import com.devconnect.DevConnect.dto.project.ProjectMemberResponseDTO;
import com.devconnect.DevConnect.dto.project.ProjectResponseDTO;
import com.devconnect.DevConnect.dto.project.UpdateProjectRequestDTO;
import com.devconnect.DevConnect.model.Developer;
import com.devconnect.DevConnect.model.Project;
import com.devconnect.DevConnect.model.ProjectMember;
import com.devconnect.DevConnect.model.Skill;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Component
public class ProjectMapper {

    private final DeveloperMapper developerMapper;

    public ProjectMapper(DeveloperMapper developerMapper) {
        this.developerMapper = developerMapper;
    }

    public Project toEntity(CreateProjectRequestDTO request, Developer owner,
                            List<Skill> techStack, List<ProjectMember> members) {
        Project project = new Project();
        project.setProjectTitle(request.getProjectTitle());
        project.setDescription(request.getDescription());
        project.setTechStack(techStack);
        project.setOwner(owner);
        project.setGithubUrl(request.getGithubUrl());
        if (members != null) {
            members.forEach(m -> m.setProject(project));
            project.setMembers(members);
        }
        return project;
    }

    public void applyFullUpdate(Project project, UpdateProjectRequestDTO request, Developer owner,
                                List<Skill> techStack, List<ProjectMember> members) {
        project.setProjectTitle(request.getProjectTitle());
        project.setDescription(request.getDescription());
        project.setTechStack(techStack);
        project.setOwner(owner);
        project.setGithubUrl(request.getGithubUrl());
        syncMembers(project, members);
    }

    public void applyPartialUpdate(Project project, PatchProjectRequestDTO request, Developer owner,
                                   List<Skill> techStack, List<ProjectMember> members) {
        if (request.getProjectTitle() != null) {
            project.setProjectTitle(request.getProjectTitle());
        }
        if (request.getDescription() != null) {
            project.setDescription(request.getDescription());
        }
        if (techStack != null) {
            project.setTechStack(techStack);
        }
        if (owner != null) {
            project.setOwner(owner);
        }
        if (request.getGithubUrl() != null) {
            project.setGithubUrl(request.getGithubUrl());
        }
        if (members != null) {
            syncMembers(project, members);
        }
    }

    private void syncMembers(Project project, List<ProjectMember> desiredMembers) {
        if (desiredMembers == null) {
            project.getMembers().clear();
            return;
        }
        Map<Long, ProjectMember> existingByDevId = project.getMembers().stream()
                .collect(Collectors.toMap(m -> m.getDeveloper().getDeveloperId(), Function.identity()));

        Map<Long, ProjectMember> desiredByDevId = desiredMembers.stream()
                .collect(Collectors.toMap(m -> m.getDeveloper().getDeveloperId(), Function.identity()));

        project.getMembers().removeIf(m -> !desiredByDevId.containsKey(m.getDeveloper().getDeveloperId()));

        for (ProjectMember desired : desiredMembers) {
            Long devId = desired.getDeveloper().getDeveloperId();
            ProjectMember existing = existingByDevId.get(devId);
            if (existing != null) {
                existing.setRole(desired.getRole());
            } else {
                desired.setProject(project);
                project.getMembers().add(desired);
            }
        }
    }

    public ProjectResponseDTO toResponse(Project project) {
        ProjectResponseDTO response = new ProjectResponseDTO();
        response.setProjectId(project.getProjectId());
        response.setProjectTitle(project.getProjectTitle());
        response.setDescription(project.getDescription());
        response.setTechStack(project.getTechStack() == null
                ? List.of()
                : project.getTechStack().stream().map(Skill::getName).toList());
        response.setOwner(developerMapper.toSummary(project.getOwner()));
        response.setGithubUrl(project.getGithubUrl());
        response.setCreatedAt(project.getCreatedAt());

        List<ProjectMemberResponseDTO> memberResponses = project.getMembers() == null
                ? List.of()
                : project.getMembers().stream()
                .map(m -> new ProjectMemberResponseDTO(
                        m.getDeveloper().getDeveloperId(),
                        m.getDeveloper().getName(),
                        m.getDeveloper().getEmail(),
                        m.getRole(),
                        m.getJoinedAt()))
                .toList();
        response.setMembers(memberResponses);

        return response;
    }
}
