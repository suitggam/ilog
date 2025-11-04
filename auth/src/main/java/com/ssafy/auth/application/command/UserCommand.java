package com.ssafy.auth.application.command;

import com.ssafy.auth.domain.model.aggregate.User;
import com.ssafy.auth.domain.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class UserCommand {
    private final UserRepository userRepository;

    public User createUser(String email, String provider, String providerId, String name, String picture) {
        User user = User.oauth2SignUp(email, provider, providerId);
        return userRepository.save(user);
    }
}
