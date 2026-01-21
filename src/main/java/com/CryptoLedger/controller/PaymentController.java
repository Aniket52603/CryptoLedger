package com.CryptoLedger.controller;

import com.CryptoLedger.entity.PaymentOrder;
import com.CryptoLedger.entity.User;
import com.CryptoLedger.enums.PaymentMethod;
import com.CryptoLedger.response.PaymentResponse;
import com.CryptoLedger.service.PaymentService;
import com.CryptoLedger.service.UserService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@Tag(name = "Payment Api")
public class PaymentController {

    private final PaymentService paymentService;
    private final UserService userService;

    public PaymentController(PaymentService paymentService, UserService userService) {
        this.paymentService = paymentService;
        this.userService = userService;
    }

    @PostMapping("/payment/{paymentMethod}/amount/{amount}")
    public ResponseEntity<PaymentResponse> paymentHandler(
            @RequestHeader("Authorization") String jwt,
            @PathVariable PaymentMethod paymentMethod,
            @PathVariable Long amount) throws Exception {

        User user = userService.findUserProfileByJwt(jwt);

        PaymentResponse paymentResponse;

        PaymentOrder order = paymentService.createOrder(user, amount, paymentMethod);

        if (paymentMethod.equals(PaymentMethod.STRIPE)) {
            paymentResponse = paymentService.createStripePaymentLink(user, amount, order.getId());
        } else {
            paymentResponse = paymentService.createRazorPayPaymentLink(user, amount, order.getId());
        }

        return new ResponseEntity<>(paymentResponse, HttpStatus.CREATED);
    }

}
