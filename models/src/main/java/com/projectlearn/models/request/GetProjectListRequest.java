package com.projectlearn.models.request;



import lombok.Data;

@Data
public class GetProjectListRequest {
    private String keyword;
    private int pageIndex = 1;  // Mặc định trang 1
    private int pageSize = 10;  // Mặc định 10 bản ghi/trang

    private String sortBy = "CreatedAt";
    private boolean sortDesc = true;
}