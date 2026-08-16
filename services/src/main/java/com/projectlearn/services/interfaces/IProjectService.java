package com.projectlearn.services.interfaces;

import com.projectlearn.models.request.CreateProjectRequest;
import com.projectlearn.models.request.GetProjectListRequest;
import com.projectlearn.models.request.UpdateProjectRequest;
import com.projectlearn.models.response.BaseResponse;
import com.projectlearn.models.response.PagedResult;
import com.projectlearn.models.response.ProjectResponse;

public interface IProjectService {
    BaseResponse<Void> createProject(CreateProjectRequest request);
    BaseResponse<PagedResult<ProjectResponse>> getProjectList(GetProjectListRequest request);
    BaseResponse<ProjectResponse> getProjectById(Long id);
    BaseResponse<Void> updateProject(UpdateProjectRequest request);
    BaseResponse<Void> deleteProject(Long id);
}