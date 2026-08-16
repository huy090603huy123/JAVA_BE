package com.projectlearn.models.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CreateProjectRequest {
    @NotBlank(message = "Tên dự án không được để trống")
    private String projectName;

    private String description;
}