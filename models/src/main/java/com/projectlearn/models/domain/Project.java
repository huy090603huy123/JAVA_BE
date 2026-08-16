package com.projectlearn.models.domain;

import lombok.Data;
import java.time.LocalDateTime;
@Data
public class Project {
    private Long id;
    private String projectName;
    private String description;
    private boolean isActive;
    private Integer totalRecords;
    private LocalDateTime createdAt;
}