package dev.godsendjoseph.qp_blog_api.service;

import dev.godsendjoseph.qp_blog_api.dto.request.UpdateUserRequest;
import dev.godsendjoseph.qp_blog_api.dto.response.UserResponse;

import java.util.List;
import java.util.UUID;

public interface UserService {
    UserResponse getUserById(UUID id);
    List<UserResponse> getAllUsers();
    UserResponse updateUser(UUID id, UpdateUserRequest request);
    void deleteUser(UUID id);
}
