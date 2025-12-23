package online_shop.market.entity.billing;

import jakarta.persistence.*;
import lombok.*;
import online_shop.market.entity.setting.Order;
import online_shop.market.enumaration.PaymentStatus;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    private Order order;

    private Double amount;

    @Enumerated(EnumType.STRING)
    private PaymentStatus status;

    private String provider;
}
