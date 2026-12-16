package com.devteria.demo03.dto.request;

import lombok.Data;


@Data
public class AddToCartRequest {
    private Long productId;
    private int quantity;
}
