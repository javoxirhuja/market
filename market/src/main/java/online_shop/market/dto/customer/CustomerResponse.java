package online_shop.market.dto.customer;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class CustomerResponse {

    private Long id;

    private String fio;

    private String phone;

    private String description;
}
