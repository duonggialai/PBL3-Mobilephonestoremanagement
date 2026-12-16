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
public class Payments {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "orderid")
    @JsonIgnore
    private Orders order;

    private LocalDateTime paymentdate = LocalDateTime.now();

    private Long amount;

    private String paymentstatus;
    private String txnRef;
}
