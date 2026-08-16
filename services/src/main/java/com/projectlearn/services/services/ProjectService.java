package com.projectlearn.services.services;

import com.projectlearn.models.domain.Project;
import com.projectlearn.models.request.CreateProjectRequest;
import com.projectlearn.models.request.GetProjectListRequest;
import com.projectlearn.models.request.UpdateProjectRequest;
import com.projectlearn.models.response.BaseResponse;
import com.projectlearn.models.response.PagedResult;
import com.projectlearn.models.response.ProjectResponse;
import com.projectlearn.repositories.interfaces.IProjectRepository;
import com.projectlearn.services.interfaces.IProjectService;
import com.projectlearn.services.mapper.ProjectMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProjectService implements IProjectService {

    private final IProjectRepository projectRepository;
    private final ProjectMapper projectMapper; // Tiêm Mapper vào Service

    public ProjectService(IProjectRepository projectRepository, ProjectMapper projectMapper) {
        this.projectRepository = projectRepository;
        this.projectMapper = projectMapper;
    }

    @Override
    public BaseResponse<Void> createProject(CreateProjectRequest request) {
        BaseResponse<Void> response = new BaseResponse<>();

        try {
            // 👉 SỬ DỤNG MAPPER ĐỂ BIẾN ĐỔI REQUEST THÀNH ENTITY MỘT CÁCH TỰ ĐỘNG
            Project project = projectMapper.requestToEntity(request);

            // Gọi Repository để thực thi lưu vào cơ sở dữ liệu
            projectRepository.createProject(project.getProjectName(), project.getDescription());

            response.setSuccess(true);
            response.setMessage("Thêm dự án mới thành công!");
        } catch (Exception e) {
            e.printStackTrace();
            response.setSuccess(false);
            response.setMessage("Lỗi hệ thống khi thêm dự án: " + e.getMessage());
        }

        return response;
    }

    @Override
    public BaseResponse<PagedResult<ProjectResponse>> getProjectList(GetProjectListRequest request) {
        BaseResponse<PagedResult<ProjectResponse>> response = new BaseResponse<>();
        try {
            // 1. Gọi Repository để lấy danh sách từ CSDL
            List<Project> projectEntities = projectRepository.getProjectList(
                    request.getKeyword(),
                    request.getPageIndex(),
                    request.getPageSize(),
                    request.getSortBy(),    // <-- Bổ sung tham số thứ 4
                    request.isSortDesc()
            );

            // 2. Tính toán tổng số lượng và số trang
            int totalRecords = projectEntities.isEmpty() ? 0 : projectEntities.get(0).getTotalRecords();
            int totalPages = (int) Math.ceil((double) totalRecords / request.getPageSize());

            // 3. Sử dụng Auto-Mapper chuyển từ List<Project> Entity sang List<ProjectResponse> DTO
            List<ProjectResponse> projectResponses = projectMapper.entityListToResponseList(projectEntities);

            // 4. Đóng gói kết quả phân trang
            PagedResult<ProjectResponse> pagedResult = PagedResult.<ProjectResponse>builder()
                    .items(projectResponses)
                    .pageIndex(request.getPageIndex())
                    .pageSize(request.getPageSize())
                    .totalRecords(totalRecords)
                    .totalPages(totalPages)
                    .build();

            response.setSuccess(true);
            response.setMessage("Lấy danh sách dự án thành công!");
            response.setData(pagedResult);
        } catch (Exception e) {
            e.printStackTrace();
            response.setSuccess(false);
            response.setMessage("Lỗi khi lấy danh sách: " + e.getMessage());
        }
        return response;
    }

    @Override
    public BaseResponse<ProjectResponse> getProjectById(Long id) {
        BaseResponse<ProjectResponse> response = new BaseResponse<>();
        try {
            Project project = projectRepository.getProjectById(id);
            if (project == null) {
                response.setSuccess(false);
                response.setMessage("Không tìm thấy dự án với ID: " + id);
                return response;
            }

            // Dùng MapStruct chuyển sang Response DTO
            ProjectResponse projectResponse = projectMapper.entityToResponse(project);

            response.setSuccess(true);
            response.setMessage("Lấy thông tin chi tiết dự án thành công!");
            response.setData(projectResponse);
        } catch (Exception e) {
            e.printStackTrace();
            response.setSuccess(false);
            response.setMessage("Lỗi khi lấy chi tiết dự án: " + e.getMessage());
        }
        return response;
    }

    // ====================================================
    // 2. CẬP NHẬT DỰ ÁN
    // ====================================================
    @Override
    public BaseResponse<Void> updateProject(UpdateProjectRequest request) {
        BaseResponse<Void> response = new BaseResponse<>();
        try {
            // Kiểm tra xem dự án có tồn tại không trước khi update
            Project existingProject = projectRepository.getProjectById(request.getId());
            if (existingProject == null) {
                response.setSuccess(false);
                response.setMessage("Dự án cần cập nhật không tồn tại hoặc đã bị xóa!");
                return response;
            }

            // Dùng MapStruct chuyển từ Request sang Entity
            Project project = projectMapper.updateRequestToEntity(request);

            projectRepository.updateProject(project.getId(), project.getProjectName(), project.getDescription());

            response.setSuccess(true);
            response.setMessage("Cập nhật dự án thành công!");
        } catch (Exception e) {
            e.printStackTrace();
            response.setSuccess(false);
            response.setMessage("Lỗi khi cập nhật dự án: " + e.getMessage());
        }
        return response;
    }

    // ====================================================
    // 3. XÓA MỀM DỰ ÁN
    // ====================================================
    @Override
    public BaseResponse<Void> deleteProject(Long id) {
        BaseResponse<Void> response = new BaseResponse<>();
        try {
            Project existingProject = projectRepository.getProjectById(id);
            if (existingProject == null) {
                response.setSuccess(false);
                response.setMessage("Dự án cần xóa không tồn tại hoặc đã bị xóa trước đó!");
                return response;
            }

            projectRepository.deleteProject(id);

            response.setSuccess(true);
            response.setMessage("Xóa dự án thành công!");
        } catch (Exception e) {
            e.printStackTrace();
            response.setSuccess(false);
            response.setMessage("Lỗi khi xóa dự án: " + e.getMessage());
        }
        return response;
    }
}