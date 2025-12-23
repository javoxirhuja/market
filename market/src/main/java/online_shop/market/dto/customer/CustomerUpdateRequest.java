package online_shop.market.dto.customer;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import online_shop.market.validator.annotation.CheckPhone;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class CustomerUpdateRequest {

    @NotNull(message = "id kiriting")
    private Long id;

    @NotBlank(message = "Ism va familiya kiriting")
    private String fio;

    @CheckPhone
    private String phone;

    private String description;

}
