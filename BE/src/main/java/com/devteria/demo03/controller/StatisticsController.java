package com.devteria.demo03.controller;

import com.devteria.demo03.entity.Orderdetails;
import com.devteria.demo03.entity.Orders;
import com.devteria.demo03.responsitory.OrderReponsitory;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/statistics")
@PreAuthorize("hasRole('ADMIN')")
@RequiredArgsConstructor
public class StatisticsController {
    private final OrderReponsitory orders;

    @GetMapping("/monthly-revenue")
    public List<Map<String, Object>> monthlyRevenue() {
        return orders.findAll().stream().filter(o -> !"cancelled".equalsIgnoreCase(o.getStatus()))
                .filter(o -> o.getOrderdate() != null)
                .collect(Collectors.groupingBy(o -> o.getOrderdate().format(DateTimeFormatter.ofPattern("yyyy-MM")),
                        Collectors.summingLong(o -> o.getTotalamount() == null ? 0 : o.getTotalamount())))
                .entrySet().stream().sorted(Map.Entry.comparingByKey())
                .map(e -> Map.<String, Object>of("month", e.getKey(), "revenue", e.getValue())).toList();
    }

    @GetMapping("/total-revenue")
    public Map<String, Long> totalRevenue() {
        long total = orders.findAll().stream().filter(o -> !"cancelled".equalsIgnoreCase(o.getStatus()))
                .mapToLong(o -> o.getTotalamount() == null ? 0 : o.getTotalamount()).sum();
        return Map.of("totalRevenue", total);
    }

    @GetMapping("/order-status-count")
    public List<Map<String, Object>> orderStatusCount() {
        return orders.findAll().stream().collect(Collectors.groupingBy(Orders::getStatus, Collectors.counting()))
                .entrySet().stream().map(e -> Map.<String, Object>of("status", e.getKey(), "count", e.getValue())).toList();
    }

    @GetMapping("/top-products")
    public List<Map<String, Object>> topProducts() {
        return orders.findAll().stream().filter(o -> !"cancelled".equalsIgnoreCase(o.getStatus()))
                .filter(o -> o.getDetails() != null).flatMap(o -> o.getDetails().stream())
                .filter(d -> d.getProduct() != null)
                .collect(Collectors.groupingBy(d -> d.getProduct().getName(), Collectors.summingLong(d -> d.getQuantity() == null ? 0 : d.getQuantity())))
                .entrySet().stream().sorted((a, b) -> Long.compare(b.getValue(), a.getValue())).limit(10)
                .map(e -> Map.<String, Object>of("productName", e.getKey(), "quantitySold", e.getValue())).toList();
    }
}
