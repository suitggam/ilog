// package com.ssafy.auth.presentation.event;

// import com.ssafy.auth.domain.model.User;
// import com.ssafy.auth.domain.repository.UserRepository;
// import com.ssafy.auth.infrastructure.event.dto.UserSignupEvent;
// import jakarta.transaction.Transactional;
// import lombok.RequiredArgsConstructor;
// import org.slf4j.Logger;
// import org.slf4j.LoggerFactory;
// import org.springframework.kafka.annotation.KafkaListener;
// import org.springframework.stereotype.Component;

// @Component
// @RequiredArgsConstructor
// public class UserSignupConsumer {

// private final UserRepository userRepository;
// private static final Logger log =
// LoggerFactory.getLogger(UserSignupConsumer.class);

// @Transactional
// @KafkaListener(topics = "user-signup", groupId = "auth-group")
// public void consumeSignupEvent(UserSignupEvent event) {
// log.info("Received User Signup Event: userId={}, email={}",
// event.getUserId(), event.getEmail());

// User user = User.builder()
// .id(event.getUserId())
// .email(event.getEmail())
// .password(event.getHashedPassword())
// .build();

// userRepository.save(user);

// log.info("User synced to Auth MS: userId={}", user.getId());
// }
// }
