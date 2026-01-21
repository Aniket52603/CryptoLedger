package com.CryptoLedger.entity;

import com.CryptoLedger.enums.VeriFicationType;
import lombok.Data;

@Data
public class TwoFactorAuth {

    private boolean isEnabled = false;

    private VeriFicationType sendTo;
}
