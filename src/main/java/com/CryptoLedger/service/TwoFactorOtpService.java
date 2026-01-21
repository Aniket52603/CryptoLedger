package com.CryptoLedger.service;

import com.CryptoLedger.entity.TwoFactorOtp;
import com.CryptoLedger.entity.User;

public interface TwoFactorOtpService {

    TwoFactorOtp createOtp(User user, String otp, String jwt);

    TwoFactorOtp findByUser(Long userId);

    TwoFactorOtp findById(String id);

    boolean verifyOtp(TwoFactorOtp twoFactorOtp, String otp);

    void deleteOtp(TwoFactorOtp twoFactorOtp);


}
