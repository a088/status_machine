package com.coffee.service;


 
import com.coffee.domain.Order;

import java.util.Map;
 
public interface OrderService {
    //创建订单
    Order create();
 
    //发起支付
    Order pay(Integer id);
    //发起支付
    Order cancel(Integer id);
 
    //订单发货
    Order deliver(Integer id);
 
    //订单收货
    Order receive(Integer id);
 
    //获取所有订单信息
    //模拟数据存储的订单信息，生产中用数据库存储
    Map<Integer, Order> getOrders();
}
