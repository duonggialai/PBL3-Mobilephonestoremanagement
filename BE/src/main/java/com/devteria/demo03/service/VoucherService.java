package com.devteria.demo03.service;

import com.devteria.demo03.entity.Voucher;
import com.devteria.demo03.responsitory.VoucherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class VoucherService {
    @Autowired
    private VoucherRepository voucherRepository;

    public Voucher applyVoucher(String code , long totalAmount){
        Voucher voucher = voucherRepository.findByCode(code).orElseThrow(() -> new RuntimeException("Voucher không tồn tại"));
        if (voucher != null && voucher.getActive() && voucher.getStartDate().isBefore(java.time.LocalDateTime.now()) && voucher.getEndDate().isAfter(java.time.LocalDateTime.now())) {
            if (totalAmount >= voucher.getMinOrderAmount()) {
                return voucher;
            } else {
                throw new RuntimeException("Đơn hàng không đủ điều kiện áp dụng mã giảm giá");
            }
        } else {
            throw new RuntimeException("Mã giảm giá không hợp lệ hoặc đã hết hạn");
        }
    }
    public long calculateDiscountedAmount(long totalAmount, Voucher voucher) {
        if (voucher.getDiscountAmount() != null && voucher.getDiscountAmount() > 0) {
            return totalAmount - voucher.getDiscountAmount();
        } else if (voucher.getDiscountPercent() != null && voucher.getDiscountPercent() > 0) {
            return totalAmount - (totalAmount * voucher.getDiscountPercent() / 100);
        }
        return totalAmount;
    }
    public void updateUsedCount(Voucher voucher) {
        voucher.setUsedCount(voucher.getUsedCount() + 1);
        voucherRepository.save(voucher);
    }
}
