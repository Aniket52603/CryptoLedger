package com.CryptoLedger.controller;

import com.CryptoLedger.entity.PaymentDetails;
import com.CryptoLedger.entity.User;
import com.CryptoLedger.service.PaymentDetailService;
import com.CryptoLedger.service.UserService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/paymentdetail")
@Tag(name = "Payment Details")
public class PaymentDetailController {

    private final PaymentDetailService paymentDetailService;
    private final UserService userService;

    public PaymentDetailController(PaymentDetailService paymentDetailService, UserService userService) {
        this.paymentDetailService = paymentDetailService;
        this.userService = userService;
    }

    @PostMapping("/paymentdetail")
    public ResponseEntity<PaymentDetails> addPaymentDetail(
            @RequestBody PaymentDetails paymentDetails,
            @RequestHeader("Authorization") String jwt) throws Exception {

        User user = userService.findUserProfileByJwt(jwt);

        PaymentDetails paymentDetails1 = paymentDetailService.createPaymentDetails(
                paymentDetails.getAccountNumber(),
                paymentDetails.getAccountHolderName(),
                paymentDetails.getIfscCode(),
                paymentDetails.getBankName(),
                user
        );

        return new ResponseEntity<>(paymentDetails1, HttpStatus.OK);
    }

    @GetMapping("/paymentdetail")
    public ResponseEntity<PaymentDetails> getPaymentDetail(
            @RequestHeader("Authorization") String jwt) throws Exception {

        User user = userService.findUserProfileByJwt(jwt);
        PaymentDetails paymentDetails = paymentDetailService.getUserPaymentDetails(user);

        return new ResponseEntity<>(paymentDetails, HttpStatus.OK);
    }



}
