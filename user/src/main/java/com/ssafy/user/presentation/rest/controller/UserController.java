package com.ssafy.user.presentation.rest.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ssafy.user.application.command.UserCommandService;
import com.ssafy.user.application.query.UserQueryService;
import com.ssafy.user.common.response.ApiResponse;
import com.ssafy.user.presentation.rest.api.UserApi;
import com.ssafy.user.presentation.rest.dto.response.UserInfoResponse;

import jakarta.validation.Valid;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/users")
public class UserController implements UserApi {

    @GetMapping("/me")
    public ApiResponse<UserInfoResponse> getMyInfo(@RequestHeader("X-User-Id") String userId) {
        userService.getuserInfo(Long.parseLong(userId));
        return ApiResponse.of(200, response);
    }

}