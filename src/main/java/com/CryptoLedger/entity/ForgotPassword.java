package com.CryptoLedger.entity;

import com.ben.StockTrading.enums.VeriFicationType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import lombok.Data;

@Entity
@Data
public class ForgotPassword {

    @Id
    private String id;

    @OneToOne
    private User user;

    private String otp;

    private String email;

    private VeriFicationType veriFicationType;

    private String sendTo;


}
