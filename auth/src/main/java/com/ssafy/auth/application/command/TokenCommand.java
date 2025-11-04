package com.ssafy.auth.application.command;

import org.springframework.stereotype.Component;

import com.ssafy.auth.application.dto.TokenCookie;
import com.ssafy.auth.common.exception.BusinessException;
import com.ssafy.auth.common.exception.ErrorCode;
import com.ssafy.auth.common.jwt.JwtUtil;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class TokenCommand {

    private final JwtUtil jwtUtil;

    public TokenCookie reissueRefreshToken(String refreshToken) {
        if (!jwtUtil.validateToken(refreshToken)) {
            throw new BusinessException(ErrorCode.AUTH_INVALID_TOKEN);
        }

        long userId = jwtUtil.getUserIdFromToken(refreshToken);
        String newAccessToken = jwtUtil.createAccessToken(userId);

        return TokenCookie.of(newAccessToken, refreshToken);
    }

}
