package online_shop.market.service.impl;

import lombok.RequiredArgsConstructor;
import online_shop.market.dto.user.UserCreateRequest;
import online_shop.market.dto.user.UserResponse;
import online_shop.market.dto.user.UserUpdateRequest;
import online_shop.market.entity.user.SystemUser;
import online_shop.market.handler.CustomNotFoundException;
import online_shop.market.helper.ValidString;
import online_shop.market.repository.UserRepository;
import online_shop.market.service.SystemUserService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class SystemUserServiceImpl implements SystemUserService {

    private final UserRepository userRepository;

    @Override
    public void createUser(UserCreateRequest request) {
        SystemUser systemUser = new SystemUser();
        systemUser.setFio(request.getFio());
        systemUser.setPhone(request.getPhone());
        systemUser.setRole(request.getRole());
        systemUser.setUsername(request.getUsername());
        systemUser.setPassword(request.getPassword());
        userRepository.save(systemUser);
    }

    @Override
    public void updateUser(UserUpdateRequest request) {
        Optional<SystemUser> optionalUser = userRepository.findById(request.getId());
        if (optionalUser.isEmpty()){
            throw new CustomNotFoundException("SystemUser not founded ");
        }

        SystemUser systemUser = optionalUser.get();
        systemUser.setFio(request.getFio().toUpperCase());
        systemUser.setPhone(request.getPhone());
        systemUser.setUsername(request.getUsername());
        systemUser.setRole(request.getRole());

        if (ValidString.check(request.getPassword())){
            systemUser.setPassword(request.getPassword());
        }

    }

    @Override
    public List<UserResponse> getAllUsers() {
        List<SystemUser> userResponseList = userRepository.findAll();
        List<UserResponse> responses = new ArrayList<>();

        for (SystemUser systemUser : userResponseList){
            responses.add(matToResponse(systemUser));
        }
        return responses;
    }

    @Override
    public UserResponse getUSerById(Long id) {
        Optional<SystemUser> optionalSystemUser = userRepository.findById(id);
            if (optionalSystemUser.isEmpty()) {
                throw new CustomNotFoundException("User not founded");
            }

            SystemUser systemUser = optionalSystemUser.get();
            return this.getUSer(systemUser);
    }

    @Override
    public void deleteUserById(Long id) {
        Optional<SystemUser> optionalSystemUser = userRepository.findById(id);
        if (optionalSystemUser.isEmpty()){
            throw new CustomNotFoundException("User not founded");
        }

        SystemUser systemUser = optionalSystemUser.get();
        systemUser.setDeleted(true);

        userRepository.save(systemUser);
    }

      public UserResponse getUSer(SystemUser systemUser){
        return UserResponse.builder()
                .id(systemUser.getId())
                .fio(systemUser.getFio())
                .phone(systemUser.getPhone())
                .username(systemUser.getUsername())
                .role(systemUser.getRole())
                .build();
      }

      private UserResponse matToResponse(SystemUser systemUser){
        return UserResponse.builder()
                .id(systemUser.getId())
                .fio(systemUser.getFio())
                .phone(systemUser.getPhone())
                .username(systemUser.getUsername())
                .role(systemUser.getRole())
                .build();
      }
}
