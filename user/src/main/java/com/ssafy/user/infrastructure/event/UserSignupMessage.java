package com.ssafy.user.infrastructure.event;

import com.ssafy.user.domain.model.entity.User;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class UserSignupMessage {
    private Long userId;
    private String email;
    private String hashedPassword;
    private String role;

    public static UserSignupMessage fromEntity(User user) {
        UserSignupMessage message = new UserSignupMessage();
        message.userId = user.getId();
        message.email = user.getEmail();
        message.hashedPassword = user.getPassword();
        message.role = user.getRole().name();
        return message;
    }
}
