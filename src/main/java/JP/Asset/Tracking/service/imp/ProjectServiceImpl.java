package JP.Asset.Tracking.service.impl;

import JP.Asset.Tracking.dto.*;
import JP.Asset.Tracking.entity.*;
import JP.Asset.Tracking.repository.*;
import JP.Asset.Tracking.service.ProjectService;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProjectServiceImpl implements ProjectService {

    private final ProjectRepository projectRepository;
    private final LandOwnerRepository landOwnerRepository;
    private final ProjectSurveyRepository surveyRepository;
    private final ProjectDocumentRepository documentRepository;

    @Override
    @Transactional
    public String saveProject(ProjectDTO dto) {

        if (dto == null) {
            throw new RuntimeException("Project Data Cannot Be Empty");
        }

        // 1️⃣ Save Project
        ProjectEntity project = mapProject(dto);
        project = projectRepository.save(project);

        Integer projectId = project.getProjectId();

        // 2️⃣ Save Child Tables
        saveLandOwners(dto, projectId);
        saveSurveys(dto, projectId);
        saveDocuments(dto, projectId);

        return "Project Created Successfully";
    }

    // ---------- PROJECT MAPPING ----------
    private ProjectEntity mapProject(ProjectDTO dto) {
        ProjectEntity entity = new ProjectEntity();

        entity.setCompanyId(dto.getCompanyId());
        entity.setProjectName(dto.getProjectName());
        entity.setAddress(dto.getAddress());
        entity.setVillageId(dto.getVillageId());
        entity.setExtent(dto.getExtent());

        entity.setBusinessModel(dto.getBusinessModel());
        entity.setProjectType(dto.getProjectType());
        entity.setProjectPhase(dto.getProjectPhase());

        entity.setRemarks(dto.getRemarks());
        entity.setStatusId(34);

        entity.setAddedBy("ADMIN");
        entity.setAddedIp("127.0.0.1");
        entity.setAddedOn(LocalDateTime.now());

        return entity;
    }

    // ---------- SAVE LAND OWNERS ----------
    private void saveLandOwners(ProjectDTO dto, Integer projectId) {
        if (dto.getLandOwners() == null || dto.getLandOwners().isEmpty()) {
            return;
        }

        List<LandOwnerEntity> owners = new ArrayList<>();
        dto.getLandOwners().forEach(owner -> {
            LandOwnerEntity entity = new LandOwnerEntity();

            entity.setProjectId(projectId);
            entity.setName(owner.getName());
            entity.setFatherName(owner.getFatherName());
            entity.setMobile(owner.getMobile());
            entity.setAadharLast6(owner.getAadharLast6());
            entity.setPanNumber(owner.getPanNumber());
            entity.setLandaddress(owner.getLandaddress());

            owners.add(entity);
        });

        landOwnerRepository.saveAll(owners);
    }

    // ---------- SAVE SURVEYS ----------
    private void saveSurveys(ProjectDTO dto, Integer projectId) {
        if (dto.getSurveys() == null || dto.getSurveys().isEmpty()) {
            return;
        }

        List<ProjectSurveyEntity> surveys = new ArrayList<>();
        dto.getSurveys().forEach(survey -> {
            ProjectSurveyEntity entity = new ProjectSurveyEntity();

            entity.setProjectId(projectId);
            entity.setSurveyNumber(survey.getSurveyNumber());

            surveys.add(entity);
        });

        surveyRepository.saveAll(surveys);
    }

    // ---------- SAVE DOCUMENTS ----------
    private void saveDocuments(ProjectDTO dto, Integer projectId) {
        if (dto.getDocuments() == null || dto.getDocuments().isEmpty()) {
            return;
        }

        List<ProjectDocumentEntity> documents = new ArrayList<>();
        dto.getDocuments().forEach(doc -> {
            ProjectDocumentEntity entity = new ProjectDocumentEntity();

            entity.setProjectId(projectId);
            entity.setDocumentType(doc.getDocumentType());

            documents.add(entity);
        });

        documentRepository.saveAll(documents);
    }

    // =========================
    // GET ALL PROJECTS
    // =========================
    @Override
    public List<ProjectDTO> getAllProjects() {

        List<ProjectEntity> projects = projectRepository.findAll();
        List<ProjectDTO> dtoList = new ArrayList<>();

        for (ProjectEntity p : projects) {
            ProjectDTO dto = mapToDTO(p);
            dtoList.add(dto);
        }

        return dtoList;
    }

    // =========================
    // GET SINGLE PROJECT BY ID
    // =========================
    @Override
    public ProjectDTO getProjectById(Integer projectId) {
        ProjectEntity project = projectRepository.findById(projectId)
                .orElseThrow(() -> new RuntimeException("Project not found with ID: " + projectId));

        return mapToDTO(project);
    }

    // ---------- MAP PROJECT ENTITY TO DTO ----------
    private ProjectDTO mapToDTO(ProjectEntity p) {

        ProjectDTO dto = new ProjectDTO();
        dto.setProjectId(p.getProjectId());
        dto.setCompanyId(p.getCompanyId());
        dto.setProjectName(p.getProjectName());
        dto.setAddress(p.getAddress());
        dto.setVillageId(p.getVillageId());
        dto.setExtent(p.getExtent());
        dto.setBusinessModel(p.getBusinessModel());
        dto.setProjectType(p.getProjectType());
        dto.setProjectPhase(p.getProjectPhase());
        dto.setRemarks(p.getRemarks());

        // Fetch Land Owners
        List<LandOwnerEntity> owners = landOwnerRepository.findByProjectId(p.getProjectId());
        List<LandOwnerDTO> ownerDTOs = owners.stream().map(o -> {
            LandOwnerDTO ld = new LandOwnerDTO();
            ld.setLandOwnerId(o.getLandOwnerId());
            ld.setProjectId(o.getProjectId());
            ld.setName(o.getName());
            ld.setFatherName(o.getFatherName());
            ld.setMobile(o.getMobile());
            ld.setAadharLast6(o.getAadharLast6());
            ld.setPanNumber(o.getPanNumber());
            ld.setLandaddress(o.getLandaddress());
            return ld;
        }).collect(Collectors.toList());
        dto.setLandOwners(ownerDTOs);

        // Fetch Surveys
        List<ProjectSurveyEntity> surveys = surveyRepository.findByProjectId(p.getProjectId());
        List<ProjectSurveyDTO> surveyDTOs = surveys.stream().map(s -> {
            ProjectSurveyDTO sd = new ProjectSurveyDTO();
            sd.setSurveyId(s.getSurveyId());
            sd.setProjectId(s.getProjectId());
            sd.setSurveyNumber(s.getSurveyNumber());
            return sd;
        }).collect(Collectors.toList());
        dto.setSurveys(surveyDTOs);

        // Fetch Documents
        List<ProjectDocumentEntity> docs = documentRepository.findByProjectId(p.getProjectId());
        List<ProjectDocumentDTO> docDTOs = docs.stream().map(d -> {
            ProjectDocumentDTO dd = new ProjectDocumentDTO();
            dd.setDocumentId(d.getDocumentId());
            dd.setProjectId(d.getProjectId());
            dd.setDocumentType(d.getDocumentType());
            return dd;
        }).collect(Collectors.toList());
        dto.setDocuments(docDTOs);

        return dto;
    }

    // =========================
    // DELETE PROJECT
    // =========================
    @Override
    public String deleteProject(Integer projectId) {
        projectRepository.deleteById(projectId);
        return "Project deleted successfully";
    }
}