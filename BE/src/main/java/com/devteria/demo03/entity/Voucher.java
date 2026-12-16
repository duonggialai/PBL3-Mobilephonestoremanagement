package com.devteria.demo03.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "voucher")
public class Voucher {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String code;

    private String description;

    private Integer discountPercent;
    private Long discountAmount;
    private Long minOrderAmount;// đơn hàng tối thiểu

    private Integer maxUses;//số lượt sử dụng tối đa
    private Integer usedCount;// số lượt đã sử dụng

    private LocalDateTime startDate;
    private LocalDateTime endDate;

    private Boolean active;
}

