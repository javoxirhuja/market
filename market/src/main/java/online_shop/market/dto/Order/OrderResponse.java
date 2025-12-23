package online_shop.market.dto.Order;

import lombok.*;
import online_shop.market.enumaration.OrderStatus;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class OrderResponse {
    private Integer orderId;
    private Double totalPrice;
    private OrderStatus status;
}
