package dev.godsendjoseph.qp_blog_api.service;

import lombok.RequiredArgsConstructor;
import net.datafaker.Faker;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;
import dev.godsendjoseph.qp_blog_api.model.User;
import dev.godsendjoseph.qp_blog_api.repository.UserRepository;

import java.time.LocalDateTime;

@Service
@Profile("dev")
@RequiredArgsConstructor
public class SeederService {

    private final UserRepository userRepository;
    private final Faker faker = new Faker();

    public int seedUsers(int count) {
        if (count <= 0) return 0;

        for (int i = 0; i < count; i++) {
            User user = new User();
            user.setName(faker.name().fullName());
            user.setEmail(faker.internet().emailAddress());
            user.setPhone(faker.phoneNumber().cellPhone());
            user.setCreatedAt(LocalDateTime.now());
            user.setUpdatedAt(LocalDateTime.now());
            userRepository.save(user);
        }
        return count;
    }

}
