package com.projectlearn.response;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class ProjectResponse {
    private Long id;
    private String projectName;
    private String description;
    private LocalDateTime createdAt;
    private boolean active;
}