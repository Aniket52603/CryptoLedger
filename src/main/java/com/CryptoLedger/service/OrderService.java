package com.CryptoLedger.service;


import com.CryptoLedger.entity.Coin;
import com.CryptoLedger.entity.Order;
import com.CryptoLedger.entity.OrderItem;
import com.CryptoLedger.entity.User;
import com.CryptoLedger.enums.OrderType;

import java.util.List;

public interface OrderService {

    public Order createOrder(User user, OrderItem orderItem, OrderType orderType);

    public Order getOrderById(Long orderId);

    public List<Order> getAllOrdersOfUser(Long userId, OrderType orderType, String assetName);

    public Order processOrder(Coin coin, double quantity, OrderType orderType, User user) throws Exception;

}
