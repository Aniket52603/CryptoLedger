package com.CryptoLedger.request;

import com.CryptoLedger.enums.OrderType;
import lombok.Data;

@Data
public class CreateOrderRequest {

    private String coinId;
    private double quantity;
    private OrderType orderType;
}
