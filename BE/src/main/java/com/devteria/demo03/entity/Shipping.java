package com.devteria.demo03.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Shipping {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "orderid")
    @JsonIgnore
    private Orders order;

    private LocalDateTime shippingdate = LocalDateTime.now();
    private LocalDateTime estimateddeliverydate;
    private String shippingstatus;
    private String trackingnumber;
}
