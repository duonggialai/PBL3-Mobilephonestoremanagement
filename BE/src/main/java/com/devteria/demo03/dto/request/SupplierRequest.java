package com.devteria.demo03.dto.request;

import lombok.Data;

@Data
public class SupplierRequest {
    private String suppliername;
    private String contactemail;
    private String contactphone;
    private String description;
}

