package online_shop.market.dto.customer;

import jakarta.validation.constraints.NotBlank;
import lombok.*;
import online_shop.market.validator.annotation.CheckPhone;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class CustomerCreateRequest {

    @NotBlank(message = "Ism va familiya kiriting ")
    private String fio;

    @CheckPhone
    private String phone;

    private String description;

}
