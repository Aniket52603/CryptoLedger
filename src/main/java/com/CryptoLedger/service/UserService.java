package com.CryptoLedger.service;


import com.CryptoLedger.entity.User;
import com.CryptoLedger.enums.VeriFicationType;

public interface UserService {

    public User findUserProfileByJwt(String jwt) throws Exception;

    public User findUserProfileByEmail(String email) throws Exception;

    public User findUserById(Long userId);

    public User enableTwoFactorAuth(VeriFicationType veriFicationType,
                                    String sendTo,
                                    User user);

    public User updatePassword(User user, String password);
}
