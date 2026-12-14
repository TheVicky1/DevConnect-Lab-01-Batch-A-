package com.devconnect.DevConnect.repository;

import com.devconnect.DevConnect.model.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProjectRepository extends JpaRepository<Project, Long> {

    List<Project> findByOwnerDeveloperId(Long ownerId);

    boolean existsByProjectTitleIgnoreCaseAndOwnerDeveloperId(String projectTitle, Long ownerId);

    @Query("""
            SELECT DISTINCT p FROM Project p
            JOIN p.techStack ts
            WHERE LOWER(ts.name) = LOWER(:skill)
            """)
    List<Project> findBySkill(@Param("skill") String skill);

    @Query("""
            SELECT DISTINCT p FROM Project p
            LEFT JOIN p.members m
            WHERE p.owner.developerId = :developerId OR m.developer.developerId = :developerId
            """)
    List<Project> findProjectsByDeveloperId(@Param("developerId") Long developerId);
}
