package online_shop.market.dto.user;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import online_shop.market.enumaration.Role;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserCreateResponse {

    @NotBlank(message = "Ism va familiya kiriting")
    private String fio;


    private String phone;
    private Role role;
    private String username;
    private String password;

}
