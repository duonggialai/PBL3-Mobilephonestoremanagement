package com.devteria.demo03.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Suppliers {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String suppliername;
    private String contactemail;
    private String contactphone;
    private String description;

    @Column(name = "createdat")
    private LocalDateTime createdAt = LocalDateTime.now();

    // Nếu có quan hệ với products thì thêm:
     @OneToMany(mappedBy = "supplier")
     @JsonIgnore
     private List<Products> products;
}

