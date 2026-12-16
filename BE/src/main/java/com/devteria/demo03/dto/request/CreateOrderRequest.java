package com.devteria.demo03.dto.request;

import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class CreateOrderRequest {
     String shippingaddress;
     String paymentmethod;
     List<OrderItem> items;

    @Data
    public static class OrderItem {
         Long productid;
         Long quantity;
         Long price;
    }
}

