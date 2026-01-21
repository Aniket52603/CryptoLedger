package com.CryptoLedger.service;


import com.CryptoLedger.entity.Order;
import com.CryptoLedger.entity.User;
import com.CryptoLedger.entity.Wallet;

public interface WalletService {

    public Wallet getUserWallet(User user);

    public Wallet addFundsToWallet(Wallet wallet, Long amount);

    public Wallet findWalletById(Long walletId) throws Exception;

    public Wallet walletToWalletTransfer(User sender, Wallet receiver, Long amount) throws Exception;

    public Wallet payOrderPayment(Order order, User user) throws Exception;


}
