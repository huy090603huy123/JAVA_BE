package com.projectlearn.repositories.interfaces;

import com.projectlearn.models.domain.Project;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface IProjectRepository {
    void createProject(
            @Param("projectName") String projectName,
            @Param("description") String description
    );

    List<Project> getProjectList(
            @Param("keyword") String keyword,
            @Param("pageIndex") int pageIndex,
            @Param("pageSize") int pageSize,
            @Param("sortBy") String sortBy,
            @Param("sortDesc") boolean sortDesc
    );

    Project getProjectById(@Param("id") Long id);

    // 2. Cập nhật dự án (trả về số dòng bị ảnh hưởng)
    int updateProject(
            @Param("id") Long id,
            @Param("projectName") String projectName,
            @Param("description") String description
    );

    // 3. Xóa mềm dự án (trả về số dòng bị ảnh hưởng)
    int deleteProject(@Param("id") Long id);
}