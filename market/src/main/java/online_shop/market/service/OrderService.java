package online_shop.market.service;

import online_shop.market.dto.Order.CreateOrderRequest;
import online_shop.market.entity.billing.Payment;

public interface OrderService {
    void createOrder(CreateOrderRequest request, Integer userId);
    Payment payOrder(Integer id);
}
