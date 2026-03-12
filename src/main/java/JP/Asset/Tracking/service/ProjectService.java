package JP.Asset.Tracking.service;

import JP.Asset.Tracking.dto.ProjectDTO;

import java.util.List;

public interface ProjectService {

    // ------------------------------
    // Save a new project
    // ------------------------------
    String saveProject(ProjectDTO dto);

    // ------------------------------
    // Get all projects (for Project List screen)
    // ------------------------------
    List<ProjectDTO> getAllProjects();

    // ------------------------------
    // Get a single project by ID (for edit)
    // ------------------------------
    ProjectDTO getProjectById(Integer projectId);

    // ------------------------------
    // Delete a project by ID
    // ------------------------------
    String deleteProject(Integer projectId);
}