package com.ssafy.user.api.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ssafy.user.api.dto.SignupRequest;
import com.ssafy.user.api.dto.UserDto;
import com.ssafy.user.api.service.UserService;
import com.ssafy.user.common.config.SecurityConfig;

@WebMvcTest(UserController.class)
@Import(SecurityConfig.class)
public class UserControllerTest {

    @MockitoBean
    private UserService userService;

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    private final String USER_ID = "101";
    private final String USER_EMAIL = "test@email.com";
    private final String USER_PASSWORD = "password";

    @Test
    @DisplayName("내 정보 조회 성공 테스트")
    void getMyInfoSuccessTest() throws Exception {

        UserInfoResponse responseDto = new UserInfoResponse(Long.parseLong(USER_ID), USER_EMAIL);

        when(userService.getInfo(USER_ID)).thenReturn(responseDto);

        mockMvc.perform(get("/api/v1/users/me")
                .header("X-User-Id", USER_ID))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.email").value(responseDto.getEmail()));
    }

    @Test
    @DisplayName("회원가입 성공 테스트")
    void signupSuccessTest() throws Exception {
        SignupRequest requestDto = new SignupRequest(USER_EMAIL, USER_PASSWORD);
        UserInfoResponse responseDto = new UserInfoResponse(Long.parseLong(USER_ID), USER_EMAIL);

        when(userService.signup(any(SignupRequest.class))).thenReturn(responseDto);

        mockMvc.perform(post("/api/v1/users/signup")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(requestDto)))
                .andExpect(status().isCreated());
    }
}
