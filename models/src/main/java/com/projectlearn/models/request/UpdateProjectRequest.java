package com.projectlearn.models.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UpdateProjectRequest {

    @NotNull(message = "ID dự án không được để trống")
    private Long id;

    @NotBlank(message = "Tên dự án không được để trống")
    private String projectName;

    private String description;
}