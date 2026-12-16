package com.devteria.demo03.dto.request;


import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ProductUpdateRequest {
    int supplierid;
    int categoryid;
    LocalDate created_date;
    LocalDate modified_date;
    int price;
    int quantity;
    int total_rating;
    int total_sold;
    String created_by;
    String modified_by;
    String battery;
    String bluetooth;
    String color;
    String cpu;
    String description;
    String front_camera;
    String name;
    String ram;
    String rear_camera;
    String rom;
    String screen;
    String sim_slot;
    String status;
    String warranty;
    String weight;
    String main_image_url;
}

