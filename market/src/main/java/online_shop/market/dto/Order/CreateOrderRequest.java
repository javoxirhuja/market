package online_shop.market.dto.Order;

import lombok.*;
import online_shop.market.entity.setting.OrderItem;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class CreateOrderRequest {
    private List<OrderItem> itemList;
}
