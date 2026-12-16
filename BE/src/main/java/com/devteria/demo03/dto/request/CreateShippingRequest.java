package com.devteria.demo03.dto.request;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class CreateShippingRequest {
    private Long orderid;
    private LocalDateTime estimateddeliverydate;
    private String shippingStatus;
    private String trackingNumber;
}
