package com.ssafy.user.presentation.rest.dto.response;

import lombok.Builder;

@Builder
public record UserInfoResponse(
                Long id,
                String email) {
}
