package com.devteria.demo03.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@Entity
public class Orderdetails {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
     Long id;

    @ManyToOne
    @JoinColumn(name = "orderid")
    @JsonBackReference
    Orders order;

    @ManyToOne
    @JoinColumn(name = "productid")
    Products product;

    Long quantity;
    Long price;
}

