package com.ssafy.user.application.command;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ssafy.user.common.exception.BusinessException;
import com.ssafy.user.common.exception.ErrorCode;
import com.ssafy.user.domain.model.entity.User;
import com.ssafy.user.domain.repository.UserRepository;
import com.ssafy.user.infrastructure.event.UserSignupMessage;

import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class UserCommandService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final KafkaTemplate<String, Object> kafkaTemplate;

    public UserInfoResponse signup(SignupRequest signupRequest) {

        userRepository.findByEmail(signupRequest.getEmail())
                .ifPresent(user -> {
                    throw new BusinessException(ErrorCode.DUPLICATED_EMAIL);
                });
        User userToSave = User.builder()
                .email(signupRequest.getEmail())
                .password(passwordEncoder.encode(signupRequest.getPassword()))
                .build();
        User savedUser = userRepository.save(userToSave);

        UserSignupMessage event = UserSignupMessage.fromEntity(savedUser);

        String topicName = "user-signup";
        kafkaTemplate.send(topicName, event);

        return UserInfoResponse.fromEntity(savedUser);
    }
}
