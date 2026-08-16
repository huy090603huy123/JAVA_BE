package com.projectlearn.services.interfaces;

import com.projectlearn.request.CreateProjectRequest;
import com.projectlearn.request.GetProjectListRequest;
import com.projectlearn.request.UpdateProjectRequest;
import com.projectlearn.response.BaseResponse;
import com.projectlearn.response.PagedResult;
import com.projectlearn.response.ProjectResponse;

public interface IProjectService {
    BaseResponse<Void> createProject(CreateProjectRequest request);
    BaseResponse<PagedResult<ProjectResponse>> getProjectList(GetProjectListRequest request);
    BaseResponse<ProjectResponse> getProjectById(Long id);
    BaseResponse<Void> updateProject(UpdateProjectRequest request);
    BaseResponse<Void> deleteProject(Long id);
}