package online_shop.market.entity.setting;

import jakarta.persistence.*;
import lombok.*;
import online_shop.market.entity.user.SystemUser;
import online_shop.market.enumaration.OrderStatus;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "orders")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private SystemUser systemUser;

    @Enumerated(EnumType.STRING)
    private OrderStatus status = OrderStatus.CREATED;


    private Double totalPrice;

    private LocalDateTime createdAt;
    @OneToMany(mappedBy = "order" , cascade = CascadeType.ALL)
    private List<OrderItem> items;
}
