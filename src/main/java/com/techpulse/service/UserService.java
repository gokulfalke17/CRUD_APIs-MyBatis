package com.techpulse.service;

import com.techpulse.dto.UserRequest;
import com.techpulse.dto.UserResponse;
import com.techpulse.entity.User;
import com.techpulse.exception.UserNotFoundException;
import com.techpulse.mapper.UserMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserMapper mapper;

    public UserResponse createUser(UserRequest request) {
       var user = new User();
         user.setName(request.name());
         user.setEmail(request.email());

         mapper.insert(user);

         return new UserResponse(user.getId(), user.getName(), user.getEmail());
    }


    public UserResponse getUserById(Long id) {
        var user = mapper.findById(id);
        if (user == null) {
            throw new UserNotFoundException(String.valueOf(id));
        }
        return new UserResponse(user.getId(), user.getName(), user.getEmail());
    }

    public List<UserResponse> getAllUsers() {
        var users = mapper.findAll();
        return users.stream()
                .map(user -> new
                        UserResponse(user.getId(), user.getName(), user.getEmail()))
                .toList();
    }

    public UserResponse updateUser(Long id, UserRequest request) {
        var user = new User(id, request.name(), request.email());
        var updated = mapper.update(user);
        if (updated == 0) {
            throw new UserNotFoundException(String.valueOf(id));
        }
        return new UserResponse(user.getId(), user.getName(), user.getEmail());
    }

    public void deleteUser(Long id) {
        var deleted = mapper.deleteById(id);
        if (deleted == 0) {
            throw new UserNotFoundException(String.valueOf(id));
        }
     }

}
