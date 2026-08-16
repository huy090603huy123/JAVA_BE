package com.projectlearn.api.controllers;

import com.projectlearn.models.request.CreateProjectRequest;
import com.projectlearn.models.request.GetProjectListRequest;
import com.projectlearn.models.request.UpdateProjectRequest;
import com.projectlearn.models.response.BaseResponse;
import com.projectlearn.models.response.PagedResult;
import com.projectlearn.models.response.ProjectResponse;
import com.projectlearn.services.interfaces.IProjectService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/projects")
public class ProjectController {

    private final IProjectService projectService;

    public ProjectController(IProjectService projectService) {
        this.projectService = projectService;
    }

    @PostMapping("/add")
    public ResponseEntity<BaseResponse<Void>> addProject(@Valid @RequestBody CreateProjectRequest request) {
        BaseResponse<Void> result = projectService.createProject(request);
        if (result.isSuccess()) {
            return ResponseEntity.ok(result);
        }
        return ResponseEntity.badRequest().body(result);
    }

    // 2. API LẤY DANH SÁCH & PHÂN TRANG (LIST)
    // Đường dẫn: GET /api/projects/list
    @GetMapping("/list")
    public ResponseEntity<BaseResponse<PagedResult<ProjectResponse>>> getProjectList(
            @ModelAttribute GetProjectListRequest request
    ) {
        BaseResponse<PagedResult<ProjectResponse>> result = projectService.getProjectList(request);
        return ResponseEntity.ok(result);
    }


    @GetMapping("/detail/{id}")
    public ResponseEntity<BaseResponse<ProjectResponse>> getProjectDetail(@PathVariable("id") Long id) {
        BaseResponse<ProjectResponse> result = projectService.getProjectById(id);
        if (result.isSuccess()) {
            return ResponseEntity.ok(result);
        }
        return ResponseEntity.status(404).body(result);
    }

    // 4. Sửa dự án: PUT /api/projects/update
    @PutMapping("/update")
    public ResponseEntity<BaseResponse<Void>> updateProject(@Valid @RequestBody UpdateProjectRequest request) {
        BaseResponse<Void> result = projectService.updateProject(request);
        if (result.isSuccess()) {
            return ResponseEntity.ok(result);
        }
        return ResponseEntity.badRequest().body(result);
    }

    // 5. Xóa dự án: DELETE /api/projects/delete/{id}
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<BaseResponse<Void>> deleteProject(@PathVariable("id") Long id) {
        BaseResponse<Void> result = projectService.deleteProject(id);
        if (result.isSuccess()) {
            return ResponseEntity.ok(result);
        }
        return ResponseEntity.badRequest().body(result);
    }
}