package com.devteria.demo03.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Reviews {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "productid")
    @JsonIgnore
    private Products product;

    @ManyToOne
    @JoinColumn(name = "userid")
    private Users user;

    private Long rating;

    private String comment;

    private LocalDateTime reviewdate = LocalDateTime.now();
}
