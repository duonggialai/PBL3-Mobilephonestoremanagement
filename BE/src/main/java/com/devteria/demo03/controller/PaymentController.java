package com.devteria.demo03.controller;

import com.devteria.demo03.configuration.VNPayConfig;
import com.devteria.demo03.dto.request.ApiResponse;
import com.devteria.demo03.dto.request.CreatePaymentRequest;
import com.devteria.demo03.dto.request.PaymentResDTO;
import com.devteria.demo03.dto.dto.TransactionStatusDTO;
import com.devteria.demo03.entity.Payments;
import com.devteria.demo03.service.PaymentService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.security.Principal;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.text.SimpleDateFormat;
import java.util.*;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    @PostMapping
    public ResponseEntity<?> create(@RequestBody CreatePaymentRequest request, Principal principal) {
        Payments payment = paymentService.createPayment(request, principal.getName());
        return ResponseEntity.ok(new ApiResponse<>(1000, "Payment created", payment));
    }
    @PostMapping("/create")
    public ResponseEntity<?> createPayment(@RequestBody CreatePaymentRequest request, Principal principal) throws UnsupportedEncodingException {
        if (VNPayConfig.secretKey == null || VNPayConfig.secretKey.isBlank() || VNPayConfig.vnp_TmnCode == null || VNPayConfig.vnp_TmnCode.isBlank())
            return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body("VNPAY_HASH_SECRET and VNPAY_TMN_CODE are required");
        Payments payment = paymentService.createPayment(request, principal.getName());
        long amount = payment.getAmount()*100;

        String vnp_TxnRef = VNPayConfig.getRandomNumber(8);
        payment.setTxnRef(vnp_TxnRef);
        paymentService.save(payment);
//        String vnp_IpAddr = VNPayConfig.getIpAddress(req);
        String vnp_TmnCode = VNPayConfig.vnp_TmnCode;

        Map<String, String> vnp_Params = new HashMap<>();
        vnp_Params.put("vnp_Version", VNPayConfig.vnp_Version);
        vnp_Params.put("vnp_Command", VNPayConfig.vnp_Command);
        vnp_Params.put("vnp_TmnCode", vnp_TmnCode);
        vnp_Params.put("vnp_Amount", String.valueOf(amount));
        vnp_Params.put("vnp_CurrCode", "VND");
        vnp_Params.put("vnp_TxnRef", vnp_TxnRef);
        vnp_Params.put("vnp_OrderInfo", "Thanh toan don hang:" + vnp_TxnRef);
        vnp_Params.put("vnp_Locale", "vn");
        vnp_Params.put("vnp_ReturnUrl", VNPayConfig.vnp_ReturnUrl);
        vnp_Params.put("vnp_IpAddr", "127.0.0.1"); // Nên thay bằng IP thực khi deploy
        vnp_Params.put("vnp_OrderType", "other"); // <-- THÊM DÒNG NÀY

// Các tham số về thời gian
//        vnp_Params.put("vnp_CreateDate", vnp_CreateDate);
//        vnp_Params.put("vnp_ExpireDate", vnp_ExpireDate);


        Calendar cld = Calendar.getInstance(TimeZone.getTimeZone("Etc/GMT+7"));
        SimpleDateFormat formatter = new SimpleDateFormat("yyyyMMddHHmmss");
        String vnp_CreateDate = formatter.format(cld.getTime());
        vnp_Params.put("vnp_CreateDate", vnp_CreateDate);

        cld.add(Calendar.MINUTE, 15);
        String vnp_ExpireDate = formatter.format(cld.getTime());
        vnp_Params.put("vnp_ExpireDate", vnp_ExpireDate);

        List fieldNames = new ArrayList(vnp_Params.keySet());
        Collections.sort(fieldNames);
        StringBuilder hashData = new StringBuilder();
        StringBuilder query = new StringBuilder();
        Iterator itr = fieldNames.iterator();
        while (itr.hasNext()) {
            String fieldName = (String) itr.next();
            String fieldValue = (String) vnp_Params.get(fieldName);
            if ((fieldValue != null) && (fieldValue.length() > 0)) {
                //Build hash data
                hashData.append(fieldName);
                hashData.append('=');
                hashData.append(URLEncoder.encode(fieldValue, StandardCharsets.US_ASCII.toString()));
                //Build query
                query.append(URLEncoder.encode(fieldName, StandardCharsets.US_ASCII.toString()));
                query.append('=');
                query.append(URLEncoder.encode(fieldValue, StandardCharsets.US_ASCII.toString()));
                if (itr.hasNext()) {
                    query.append('&');
                    hashData.append('&');
                }
            }
        }
        String queryUrl = query.toString();
        String vnp_SecureHash = VNPayConfig.hmacSHA512(VNPayConfig.secretKey, hashData.toString());
        queryUrl += "&vnp_SecureHash=" + vnp_SecureHash;
        String paymentUrl = VNPayConfig.vnp_PayUrl + "?" + queryUrl;
        PaymentResDTO paymentResDTO = new PaymentResDTO();
        paymentResDTO.setStatus("OK");
        paymentResDTO.setMessage("success");
        paymentResDTO.setUrl(paymentUrl);
        return ResponseEntity.status(HttpStatus.OK).body(paymentResDTO);
    }
    @GetMapping("/payment-info")
    public ResponseEntity<?> getPaymentInfo(@RequestParam Map<String, String> parameters,
                                            @RequestParam(value = "vnp_Amount") String amount,
                                            @RequestParam(value = "vnp_BankCode") String bankCode,
                                            @RequestParam(value = "vnp_OrderInfo") String orderInfo,
                                            @RequestParam(value = "vnp_ResponseCode") String responseCode,
                                            @RequestParam(value = "vnp_TxnRef") String txnRef

                                            ) {
        String receivedHash = parameters.get("vnp_SecureHash");
        if (receivedHash == null || VNPayConfig.secretKey == null || VNPayConfig.secretKey.isBlank()) return ResponseEntity.badRequest().body("Invalid payment signature");
        List<String> keys = new ArrayList<>(parameters.keySet());
        keys.remove("vnp_SecureHash");
        keys.remove("vnp_SecureHashType");
        Collections.sort(keys);
        StringJoiner signedData = new StringJoiner("&");
        for (String key : keys) signedData.add(URLEncoder.encode(key, StandardCharsets.US_ASCII) + "=" + URLEncoder.encode(parameters.get(key), StandardCharsets.US_ASCII));
        String expectedHash = VNPayConfig.hmacSHA512(VNPayConfig.secretKey, signedData.toString());
        if (!MessageDigest.isEqual(expectedHash.getBytes(StandardCharsets.US_ASCII), receivedHash.toLowerCase(Locale.ROOT).getBytes(StandardCharsets.US_ASCII)))
            return ResponseEntity.badRequest().body("Invalid payment signature");
        TransactionStatusDTO transactionStatusDTO = new TransactionStatusDTO();
        if (responseCode.equals("00") && "00".equals(parameters.get("vnp_TransactionStatus"))) {
            // Tìm payment theo txnRef (vnp_OrderInfo)
            Payments payment = paymentService.findByTxnRef(txnRef);
            if (payment == null || payment.getAmount() == null || payment.getAmount() * 100 != Long.parseLong(amount))
                return ResponseEntity.badRequest().body("Payment amount or reference does not match");
            if (!"PAID".equals(payment.getPaymentstatus())) {
                payment.setPaymentstatus("PAID");  // hoặc enum nếu bạn dùng enum
                paymentService.save(payment);
            }

            transactionStatusDTO.setStatus("OK");
            transactionStatusDTO.setMessage("Payment successful");
            transactionStatusDTO.setData("Transaction ID: " + orderInfo);
            System.out.println("Payment successful");

        } else {
            transactionStatusDTO.setStatus("ERROR");
            transactionStatusDTO.setMessage("Payment failed");
            transactionStatusDTO.setData("Transaction ID: " + orderInfo);
            System.out.println("Payment failed");
        }

//        Payments payment = paymentService.getPaymentInfo(amount, bankCode,  orderInfo,  responseCode);
//        return ResponseEntity.ok(new ApiResponse<>(1000, "Payment info", payment));
        return ResponseEntity.status(HttpStatus.OK).body(transactionStatusDTO);
    }
    @GetMapping
    public ResponseEntity<?> getAll() {
        return ResponseEntity.ok(new ApiResponse<>(1000, "List of payments", paymentService.getAllPayments()));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody CreatePaymentRequest request) {
        Payments payment = paymentService.updatePayment(id, request);
        return ResponseEntity.ok(new ApiResponse<>(1000, "Payment updated", payment));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        paymentService.deletePayment(id);
        return ResponseEntity.ok(new ApiResponse<>(1000, "Payment deleted", null));
    }
}
