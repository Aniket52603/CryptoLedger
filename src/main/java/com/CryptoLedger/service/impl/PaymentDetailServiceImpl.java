package com.CryptoLedger.service.impl;


import com.CryptoLedger.entity.PaymentDetails;
import com.CryptoLedger.entity.User;
import com.CryptoLedger.repo.PaymentDetailRepo;
import com.CryptoLedger.service.PaymentDetailService;
import org.springframework.stereotype.Service;

@Service
public class PaymentDetailServiceImpl implements PaymentDetailService {

    private final PaymentDetailRepo paymentDetailsRepo;

    public PaymentDetailServiceImpl(PaymentDetailRepo paymentDetailsRepo) {
        this.paymentDetailsRepo = paymentDetailsRepo;
    }

    @Override
    public PaymentDetails createPaymentDetails(String accountNumber, String accountHolder, String ifsc, String bankName, User user) {
        PaymentDetails paymentDetails = new PaymentDetails();

        paymentDetails.setAccountNumber(accountNumber);
        paymentDetails.setAccountHolderName(accountHolder);
        paymentDetails.setBankName(bankName);
        paymentDetails.setIfscCode(ifsc);
        paymentDetails.setUser(user);

        return paymentDetailsRepo.save(paymentDetails);
    }

    @Override
    public PaymentDetails getUserPaymentDetails(User user) {
        return paymentDetailsRepo.findByUserId(user.getId());
    }
}
