package com.CryptoLedger.service;


import com.CryptoLedger.entity.Coin;
import com.CryptoLedger.entity.User;
import com.CryptoLedger.entity.WatchList;

public interface WatchListService {

    public WatchList findUserWatchList(Long userId) throws Exception;

    public WatchList createWatchList(User user);

    public WatchList findById(Long watchListId);

    public Coin addItemToWatchLis(Coin coin, User user) throws Exception;

}
