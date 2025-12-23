package online_shop.market.dto.user;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;
import online_shop.market.enumaration.Role;
import online_shop.market.validator.annotation.CheckPhone;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class UserUpdateRequest {

    @NotNull(message = "id kiriting")
    private Long id;

    @NotBlank(message = "Ism va familiya kiriting")
    private String fio;

    @CheckPhone
    private String phone;

    @NotNull(message = "Rolni tanlang")
    private Role role;

    @NotBlank(message = "Login kiriting")
    @Size(min = 4, message = "Login 4 ta belgidan kop bolishi kerak")
    private String username;

    @NotBlank(message = "Password kiriting")
    @Size(min = 8, message = "Password kamida 8 ta belgidan iborat bolishi kerak")
    private String password;
}
