package com.CryptoLedger.service;


import com.CryptoLedger.entity.ForgotPassword;
import com.CryptoLedger.entity.User;
import com.CryptoLedger.enums.VeriFicationType;

public interface ForgotPasswordService {

    ForgotPassword createToken(User user, String id,
                               String otp, VeriFicationType veriFicationType,
                               String sendTo);

    ForgotPassword findByEmail(String otp);

    ForgotPassword findByUser(Long userId);

    void deleteToken(ForgotPassword forgotPassword);
}
