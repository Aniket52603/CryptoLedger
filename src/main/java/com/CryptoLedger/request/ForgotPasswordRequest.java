package com.CryptoLedger.request;

import com.CryptoLedger.enums.VeriFicationType;
import lombok.Data;

@Data
public class ForgotPasswordRequest {
    private String sendTo;
    private VeriFicationType veriFicationType;
}
