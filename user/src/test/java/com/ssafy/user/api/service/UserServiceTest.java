package com.ssafy.user.api.service;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Optional;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.ssafy.user.api.dao.UserRepository;
import com.ssafy.user.api.dto.SignupRequest;
import com.ssafy.user.api.dto.UserDto;
import com.ssafy.user.api.entity.User;
import com.ssafy.user.common.error.BusinessException;
import com.ssafy.user.common.error.ErrorCode;

@ExtendWith(MockitoExtension.class)
public class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private UserService userService;

    private final String USER_ID = "1";
    private final String USER_EMAIL = "test@email.com";
    private final String USER_PASSWORD = "password";

    @Test
    @DisplayName("내 정보 조회 성공 테스트")
    void getMyInfoSuccessTest() {

        User user = new User(Long.parseLong(USER_ID), USER_EMAIL, USER_PASSWORD);
        when(userRepository.findById(Long.parseLong(USER_ID))).thenReturn(Optional.of(user));
        UserInfoResponse result = userService.getInfo(USER_ID);
        assertThat(result.getId()).isEqualTo(user.getId());
        assertThat(result.getEmail()).isEqualTo(user.getEmail());
    }

    @Test
    @DisplayName("내 정보 조회 실패 테스트 - 유저 없음")
    void getMyInfoFailUserNotFoundTest() {

        when(userRepository.findById(Long.parseLong(USER_ID))).thenReturn(Optional.empty());
        BusinessException exception = assertThrows(BusinessException.class, () -> {
            userService.getInfo(USER_ID);
        });

        assertThat(exception.getErrorCode()).isEqualTo(ErrorCode.USER_NOT_FOUND);
    }

    @Test
    @DisplayName("회원가입 성공 테스트")
    void signupSuccessTest() {
        User user = new User(Long.parseLong(USER_ID), USER_EMAIL, USER_PASSWORD);
        SignupRequest signupRequest = new SignupRequest(USER_EMAIL, USER_PASSWORD);
        when(userRepository.findByEmail(USER_EMAIL)).thenReturn(Optional.empty());
        when(passwordEncoder.encode(USER_PASSWORD)).thenReturn(USER_PASSWORD);
        when(userRepository.save(any(User.class)))
                .thenReturn(user);

        UserInfoResponse result = userService.signup(signupRequest);
        assertThat(result.getId()).isEqualTo(user.getId());
        assertThat(result.getEmail()).isEqualTo(user.getEmail());
    }

    @Test
    @DisplayName("회원가입 실패 테스트 - 중복 이메일")
    void signupFailDuplicatedEmailTest() {
        User user = new User(Long.parseLong(USER_ID), USER_EMAIL, USER_PASSWORD);
        SignupRequest signupRequest = new SignupRequest(USER_EMAIL, USER_PASSWORD);
        when(userRepository.findByEmail(USER_EMAIL)).thenReturn(Optional.of(user));

        BusinessException exception = assertThrows(BusinessException.class, () -> {
            userService.signup(signupRequest);
        });

        assertThat(exception.getErrorCode()).isEqualTo(ErrorCode.DUPLICATED_EMAIL);
    }

}
