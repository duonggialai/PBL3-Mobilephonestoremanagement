package com.devteria.demo03.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Productimages {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @Column(nullable = false)
    String imageurl;

    public String getImageurl() {
        return com.devteria.demo03.utils.ImageUrl.forClient(imageurl);
    }

    boolean ismain;

    @ManyToOne
    @JoinColumn(name = "productid")
    @JsonBackReference
    Products product;
}
