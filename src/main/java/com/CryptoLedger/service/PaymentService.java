package com.CryptoLedger.service;

import com.CryptoLedger.entity.PaymentOrder;
import com.CryptoLedger.entity.User;
import com.CryptoLedger.enums.PaymentMethod;
import com.CryptoLedger.response.PaymentResponse;
import com.razorpay.RazorpayException;
import com.stripe.exception.StripeException;

public interface PaymentService {

    public PaymentOrder createOrder(User user, Long amount , PaymentMethod paymentMethod);

    public PaymentOrder getPaymentOrderById(Long paymentOrderId) throws Exception;

    public Boolean ProceedPaymentOrder(PaymentOrder paymentOrder, String paymentId) throws RazorpayException;

    public PaymentResponse createRazorPayPaymentLink(User user, Long amount, Long orderId) throws RazorpayException;

    public PaymentResponse createStripePaymentLink(User user, Long amount, Long orderId) throws StripeException;
}
