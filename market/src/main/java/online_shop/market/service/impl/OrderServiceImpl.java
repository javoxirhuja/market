package online_shop.market.service.impl;

import lombok.RequiredArgsConstructor;
import online_shop.market.dto.Order.CreateOrderRequest;
import online_shop.market.entity.billing.Payment;
import online_shop.market.service.OrderService;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {
    @Override
    public void createOrder(CreateOrderRequest request, Integer userId) {

    }

    @Override
    public Payment payOrder(Integer id) {
        return null;
    }
}
