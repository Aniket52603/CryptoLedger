package com.CryptoLedger.service;


import com.CryptoLedger.entity.User;
import com.CryptoLedger.entity.Withdrawal;

import java.util.List;

public interface WithdrawalService {

    public Withdrawal requestWithdrawal(Long amount, User user);

    public Withdrawal processWithdrawal(Long withdrawalId, boolean accept);

    public List<Withdrawal> getUsersWithdrawalHistory(User user);

    public List<Withdrawal> getAllWithdrawalRequest();
}
