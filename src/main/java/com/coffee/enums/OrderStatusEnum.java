package com.coffee.enums;


/**
 * 订单状态枚举
 */
public enum OrderStatusEnum {
 
    /**
     * 待付款
     */
    WAIT_PAYMENT(0),
 
    /**
     * 待发货
     */
    WAIT_DELIVER(1),
 
    /**
     * 待收货
     */
    WAIT_RECEIVE(2),
 
    /**
     * 已完成
     */
    FINISH(3),
 
    /**
     * 取消
     */
    CANCEL(4),
    ;
    /**
     * 订单状态
     */
    public final int value;
 
    OrderStatusEnum(int value) {
        this.value = value;
    }
 
    public static Object getByValue(Integer status) {
        for(OrderStatusEnum OrderStatusEnum:OrderStatusEnum.values()){
            if(OrderStatusEnum.value==status){
                return OrderStatusEnum;
            }
        }
        return null;
    }
}