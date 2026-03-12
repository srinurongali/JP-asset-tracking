package JP.Asset.Tracking.controller;

import JP.Asset.Tracking.dto.ProjectDTO;
import JP.Asset.Tracking.service.ProjectService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/project")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class ProjectController {

    private final ProjectService projectService;

    // ------------------------------
    // SAVE PROJECT
    // ------------------------------
    @PostMapping("/save")
    public String saveProject(@RequestBody ProjectDTO dto) {
        return projectService.saveProject(dto);
    }

    // ------------------------------
    // GET ALL PROJECTS
    // ------------------------------
    @GetMapping("/all")
    public List<ProjectDTO> getAllProjects() {
        return projectService.getAllProjects();
    }

    // ------------------------------
    // GET PROJECT BY ID (for Edit)
    // ------------------------------
    @GetMapping("/{id}")
    public ProjectDTO getProjectById(@PathVariable("id") Integer projectId) {
        return projectService.getProjectById(projectId);
    }

    // ------------------------------
    // DELETE PROJECT
    // ------------------------------
    @DeleteMapping("/delete/{id}")
    public String deleteProject(@PathVariable("id") Integer projectId) {
        return projectService.deleteProject(projectId);
    }
}