package online_shop.market.service.impl;

import lombok.RequiredArgsConstructor;
import online_shop.market.dto.user.UserCreateRequest;
import online_shop.market.dto.user.UserResponse;
import online_shop.market.dto.user.UserUpdateRequest;
import online_shop.market.service.UserService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    @Override
    public UserResponse createUser(UserCreateRequest request) {
        return null;
    }

    @Override
    public void updateUser(UserUpdateRequest request) {

    }

    @Override
    public List<UserResponse> getAllUsers() {
        return List.of();
    }

    @Override
    public UserResponse getUSerById(Long id) {
        return null;
    }

    @Override
    public void deleteUserById(Long id) {

    }
}
