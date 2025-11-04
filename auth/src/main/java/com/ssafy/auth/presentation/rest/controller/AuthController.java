package com.ssafy.auth.presentation.rest.controller;

import com.ssafy.auth.presentation.mapper.AuthMapper;
import com.ssafy.auth.presentation.rest.api.AuthApi;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ssafy.auth.common.response.ApiResponse;
import com.ssafy.auth.presentation.rest.dto.response.TokenResponse;
import com.ssafy.auth.application.command.AuthCommandFacade;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/auth")
public class AuthController implements AuthApi {

        private final AuthCommandFacade authCommandFacade;
        private final AuthMapper authMapper;

        @PostMapping("/reissue")
        public ResponseEntity<ApiResponse<Void>> reissueRefreshToken(
                        @CookieValue("refresh_token") String refreshToken) {

                TokenResponse tokenResponse = authMapper.toTokenResponse(authCommandFacade.reissueRefreshToken(
                                refreshToken));

                ResponseCookie accessCookie = ResponseCookie.from("access_token", tokenResponse.accessToken())
                                .path("/")
                                .httpOnly(true)
                                .secure(true)
                                .maxAge(60 * 15)
                                .sameSite("Lax")
                                .build();

                ResponseCookie refreshCookie = ResponseCookie.from("refresh_token", tokenResponse.refreshToken())
                                .path("/api/v1/auth/reissue")
                                .httpOnly(true)
                                .secure(true)
                                .maxAge(60 * 60 * 24 * 7)
                                .sameSite("Lax")
                                .build();

                return ResponseEntity.ok()
                                .header("Set-Cookie", accessCookie.toString())
                                .header("Set-Cookie", refreshCookie.toString())
                                .body(ApiResponse.of(null));
        }

}
