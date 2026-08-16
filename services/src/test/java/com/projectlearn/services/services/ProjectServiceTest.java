package com.projectlearn.services.services;

import com.projectlearn.domain.Project;
import com.projectlearn.request.CreateProjectRequest;
import com.projectlearn.request.UpdateProjectRequest;
import com.projectlearn.response.BaseResponse;
import com.projectlearn.repositories.interfaces.IProjectRepository;
import com.projectlearn.services.mapper.ProjectMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ProjectServiceTest {

    @Mock
    private IProjectRepository projectRepository;

    @Mock
    private ProjectMapper projectMapper;

    @InjectMocks
    private ProjectService projectService;

    // ==========================================
    // 1. UNIT TEST CHO CHỨC NĂNG THÊM MỚI (CREATE)
    // ==========================================
    @Test
    void testCreateProject_ShouldReturnSuccess_WhenDataIsValid() {
        // Arrange
        CreateProjectRequest request = new CreateProjectRequest();
        request.setProjectName("Project Test");
        request.setDescription("Mô tả test");

        Project mockEntity = new Project();
        mockEntity.setProjectName("Project Test");
        mockEntity.setDescription("Mô tả test");

        // Giả lập Mapper chuyển Request sang Entity
        when(projectMapper.requestToEntity(request)).thenReturn(mockEntity);

        // Giả lập Repository thực hiện thêm mới không báo lỗi
        doNothing().when(projectRepository).createProject(eq("Project Test"), eq("Mô tả test"));

        // Act
        BaseResponse<Void> response = projectService.createProject(request);

        // Assert
        assertTrue(response.isSuccess());
        assertEquals("Thêm dự án mới thành công!", response.getMessage()); // Khớp với thông điệp trong ProjectService
        verify(projectRepository, times(1)).createProject("Project Test", "Mô tả test");
    }

    // ==========================================
    // 2. UNIT TEST CHO CHỨC NĂNG CẬP NHẬT (UPDATE)
    // ==========================================
    @Test
    void testUpdateProject_ShouldReturnSuccess_WhenProjectExists() {
        // Arrange
        UpdateProjectRequest request = new UpdateProjectRequest();
        request.setId(1L);
        request.setProjectName("Project Updated");
        request.setDescription("Mô tả updated");

        Project existingProject = new Project();
        existingProject.setId(1L);
        existingProject.setProjectName("Old Name");

        Project mappedEntity = new Project();
        mappedEntity.setId(1L);
        mappedEntity.setProjectName("Project Updated");
        mappedEntity.setDescription("Mô tả updated");

        // 1. Giả lập tìm thấy dự án tồn tại theo ID
        when(projectRepository.getProjectById(1L)).thenReturn(existingProject);
        // 2. Giả lập MapStruct chuyển UpdateRequest sang Entity
        when(projectMapper.updateRequestToEntity(request)).thenReturn(mappedEntity);
        // 3. Giả lập Repository cập nhật thành công (trả về số dòng > 0)
        when(projectRepository.updateProject(eq(1L), eq("Project Updated"), eq("Mô tả updated"))).thenReturn(1);

        // Act
        BaseResponse<Void> response = projectService.updateProject(request);

        // Assert
        assertTrue(response.isSuccess());
        assertEquals("Cập nhật dự án thành công!", response.getMessage());
        verify(projectRepository, times(1)).updateProject(1L, "Project Updated", "Mô tả updated");
    }

    @Test
    void testUpdateProject_ShouldReturnFail_WhenProjectNotFound() {
        // Arrange
        UpdateProjectRequest request = new UpdateProjectRequest();
        request.setId(999L); // ID không tồn tại

        when(projectRepository.getProjectById(999L)).thenReturn(null);

        // Act
        BaseResponse<Void> response = projectService.updateProject(request);

        // Assert
        assertFalse(response.isSuccess());
        // Đảm bảo hàm update dưới repository không bao giờ được gọi khi không tìm thấy ID
        verify(projectRepository, never()).updateProject(anyLong(), anyString(), anyString());
    }

    // ==========================================
    // 3. UNIT TEST CHO CHỨC NĂNG XÓA (DELETE)
    // ==========================================
    @Test
    void testDeleteProject_ShouldReturnSuccess_WhenProjectExists() {
        // Arrange
        Long projectId = 1L;
        Project existingProject = new Project();
        existingProject.setId(projectId);

        // 1. Giả lập tìm thấy dự án
        when(projectRepository.getProjectById(projectId)).thenReturn(existingProject);
        // 2. Giả lập Repository xóa thành công
        when(projectRepository.deleteProject(projectId)).thenReturn(1);

        // Act
        BaseResponse<Void> response = projectService.deleteProject(projectId);

        // Assert
        assertTrue(response.isSuccess());
        assertEquals("Xóa dự án thành công!", response.getMessage());
        verify(projectRepository, times(1)).deleteProject(projectId);
    }

    @Test
    void testDeleteProject_ShouldReturnFail_WhenProjectNotFound() {
        // Arrange
        Long projectId = 999L;

        when(projectRepository.getProjectById(projectId)).thenReturn(null);

        // Act
        BaseResponse<Void> response = projectService.deleteProject(projectId);

        // Assert
        assertFalse(response.isSuccess());
        verify(projectRepository, never()).deleteProject(anyLong());
    }
}