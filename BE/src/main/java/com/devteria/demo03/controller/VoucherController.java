package com.devteria.demo03.controller;

import com.devteria.demo03.entity.Voucher;
import com.devteria.demo03.service.VoucherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/vouchers")
public class VoucherController {

    @Autowired
    private VoucherService voucherService;

    @PostMapping("/apply")
    public ResponseEntity<?> applyVoucher(@RequestParam String code, @RequestParam long orderAmount) {
        try {
            Voucher voucher = voucherService.applyVoucher(code, orderAmount);
            long finalAmount = voucherService.calculateDiscountedAmount(orderAmount, voucher);

            Map<String, Object> response = new HashMap<>();
            response.put("originalAmount", orderAmount);
            response.put("finalAmount", finalAmount);
            response.put("voucherCode", voucher.getCode());

            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
