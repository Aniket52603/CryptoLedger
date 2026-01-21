package com.CryptoLedger.service;


import com.CryptoLedger.entity.User;
import com.CryptoLedger.entity.VerificationCode;
import com.CryptoLedger.enums.VeriFicationType;

public interface VerificationCodeService {

    VerificationCode sendVerificationCode(User user, VeriFicationType veriFicationType);

    VerificationCode getVerificationCodeById(Long userId) throws Exception;

    VerificationCode getVerificationCodeByUserId(Long userId);

    void deleteVerificationCode(VerificationCode verificationCode);
}
