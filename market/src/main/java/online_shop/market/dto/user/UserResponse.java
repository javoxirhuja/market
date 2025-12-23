package online_shop.market.dto.user;

import lombok.*;
import online_shop.market.enumaration.Role;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class UserResponse {

    private Long id;
    private String fio;
    private String phone;
    private String username;
    private Role role;
}
