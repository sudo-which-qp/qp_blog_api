package dev.godsendjoseph.qp_blog_api.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import dev.godsendjoseph.qp_blog_api.config.CacheConfig;
import dev.godsendjoseph.qp_blog_api.dto.request.UpdateUserRequest;
import dev.godsendjoseph.qp_blog_api.dto.response.UserResponse;
import dev.godsendjoseph.qp_blog_api.exception.ResourceNotFoundException;
import dev.godsendjoseph.qp_blog_api.mapper.UserMapper;
import dev.godsendjoseph.qp_blog_api.model.User;
import dev.godsendjoseph.qp_blog_api.repository.UserRepository;
import dev.godsendjoseph.qp_blog_api.service.UserService;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Override
    @Cacheable(cacheNames = CacheConfig.USERS_CACHE, key = "#id.toString()")
    public UserResponse getUserById(UUID id) {
        User user = findUserOrThrow(id);
        return userMapper.toResponse(user);
    }

    @Override
    public List<UserResponse> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(userMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @CacheEvict(cacheNames = CacheConfig.USERS_CACHE, key = "#id.toString()")
    public UserResponse updateUser(UUID id, UpdateUserRequest request) {
        User user = findUserOrThrow(id);

        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPhone(request.getPhone());
        user.setUpdatedAt(LocalDateTime.now());

        User updated = userRepository.save(user);
        return userMapper.toResponse(updated);
    }

    @Override
    @CacheEvict(cacheNames = CacheConfig.USERS_CACHE, key = "#id.toString()")
    public void deleteUser(UUID id) {
        User user = findUserOrThrow(id);
        userRepository.delete(user);
    }

    private User findUserOrThrow(UUID id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
    }
}
