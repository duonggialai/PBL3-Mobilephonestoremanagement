package com.devteria.demo03.dto.request;

import lombok.Data;

@Data
public class CreateReviewRequest {
    private Long productid;
    private Long rating;
    private String comment;
}

