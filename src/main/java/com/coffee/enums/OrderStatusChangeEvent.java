package com.coffee.enums;

/**
 * 状态转换枚举类（事件）
 */
public enum OrderStatusChangeEvent {
    // 支付，发货，确认收货
    PAYED, DELIVERY, RECEIVED,CANCEL;
}