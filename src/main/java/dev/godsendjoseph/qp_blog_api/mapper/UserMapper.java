package dev.godsendjoseph.qp_blog_api.mapper;

import dev.godsendjoseph.qp_blog_api.dto.response.UserResponse;
import dev.godsendjoseph.qp_blog_api.model.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public UserResponse toResponse(User user) {
        return new UserResponse(
                user.getId(),
                user.getEmail(),
                user.getName(),
                user.getRole(),
                user.isEmailVerified(),
                user.getCreatedAt()
        );
    }
}
