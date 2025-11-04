package com.ssafy.auth.application.command;

import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.ssafy.auth.application.dto.TokenCookie;
import com.ssafy.auth.domain.model.aggregate.User;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class AuthCommandFacade {

    public final TokenCommand tokenCommand;
    public final UserCommand userCommand;

    public TokenCookie reissueRefreshToken(String refreshToken) {
        return tokenCommand.reissueRefreshToken(refreshToken);
    }

    @Transactional
    public User createUser(String email, String provider, String providerId, String name, String picture) {
        return userCommand.createUser(email, provider, providerId, name, picture);
    }
}
