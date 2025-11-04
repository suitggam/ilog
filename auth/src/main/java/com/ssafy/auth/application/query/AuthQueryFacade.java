package com.ssafy.auth.application.query;

import org.springframework.stereotype.Component;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class AuthQueryFacade {
    private final UserQuery userQuery;

}
