package com.CryptoLedger.service;


import com.CryptoLedger.entity.PaymentDetails;
import com.CryptoLedger.entity.User;

public interface PaymentDetailService {

    public PaymentDetails createPaymentDetails(String accountNumber,
                                               String accountHolder,
                                               String ifsc,
                                               String bankName,
                                               User user);

    public PaymentDetails getUserPaymentDetails(User user);
}
