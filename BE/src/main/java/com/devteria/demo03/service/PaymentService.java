package com.devteria.demo03.service;

import com.devteria.demo03.dto.request.CreatePaymentRequest;
import com.devteria.demo03.entity.Orders;
import com.devteria.demo03.entity.Payments;
import com.devteria.demo03.responsitory.OrderReponsitory;
import com.devteria.demo03.responsitory.PaymentReponsitory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PaymentService {

    @Autowired
    private PaymentReponsitory paymentRepository;

    @Autowired
    private OrderReponsitory orderRepository;

    public Payments createPayment(CreatePaymentRequest request, String username) {
        Orders order = orderRepository.findById(request.getOrderId())
                .orElseThrow(() -> new RuntimeException("Order not found"));
        if (!order.getUser().getUsername().equals(username))
            throw new org.springframework.security.access.AccessDeniedException("Not your order");

        Payments payment = new Payments();
        payment.setOrder(order);
        payment.setAmount(order.getTotalamount());
        return paymentRepository.save(payment);
    }
    public Payments findByTxnRef(String txnRef) {
        return paymentRepository.findByTxnRef(txnRef).orElse(null);
    }
    public List<Payments> getAllPayments() {
        return paymentRepository.findAll();
    }
    public Payments updatePayment(Long id, CreatePaymentRequest request) {
        Payments payment = paymentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Payment not found"));
        return paymentRepository.save(payment);
    }
    public void save(Payments payment) {
        paymentRepository.save(payment);
    }

    public void deletePayment(Long id) {
        if (!paymentRepository.existsById(id)) {
            throw new RuntimeException("Payment not found");
        }
        paymentRepository.deleteById(id);
    }

    //Thieu
    //Bạn có muốn giới hạn việc tạo hoặc cập nhật thanh toán chỉ được thực hiện khi đơn hàng có trạng thái cụ thể không (ví dụ "confirmed")?
}

