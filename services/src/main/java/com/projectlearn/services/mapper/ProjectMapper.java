package com.projectlearn.services.mapper;

import com.projectlearn.models.domain.Project;
import com.projectlearn.models.request.CreateProjectRequest;
import com.projectlearn.models.request.UpdateProjectRequest;
import com.projectlearn.models.response.ProjectResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProjectMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "projectName", source = "projectName")
    @Mapping(target = "description", source = "description")
    @Mapping(target = "active", constant = "true")
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "totalRecords", ignore = true)
    Project requestToEntity(CreateProjectRequest request);

    // Ánh xạ từ UpdateRequest sang Entity
    @Mapping(target = "active", constant = "true")
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "totalRecords", ignore = true)
    Project updateRequestToEntity(UpdateProjectRequest request);

    // Ánh xạ từ Entity sang Response DTO (Dùng cho xem chi tiết)
    @Mapping(target = "active", source = "active")
    ProjectResponse entityToResponse(Project project);

    // Ánh xạ danh sách
    List<ProjectResponse> entityListToResponseList(List<Project> projects);
}