package online_shop.market.service;

import online_shop.market.dto.user.UserCreateRequest;
import online_shop.market.dto.user.UserResponse;
import online_shop.market.dto.user.UserUpdateRequest;

import java.util.List;

public interface UserService {
    UserResponse createUser(UserCreateRequest request);
    void updateUser(UserUpdateRequest request);
    List<UserResponse> getAllUsers();
    UserResponse getUSerById(Long id);
    void deleteUserById(Long id);
}
