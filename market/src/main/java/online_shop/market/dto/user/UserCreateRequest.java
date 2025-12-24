package online_shop.market.dto.user;

import jakarta.validation.constraints.NotBlank;
import lombok.*;
import online_shop.market.enumaration.Role;
import online_shop.market.validator.annotation.CheckPhone;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class UserCreateRequest {

    @NotBlank(message = "Ism va familiya kiriting")
    private String fio;

    @CheckPhone
    private String phone;
    private Role role;
    private String username;
    private String password;

}
