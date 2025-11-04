package com.ssafy.auth.domain.model.vo;

import org.springframework.util.Assert;

public record Email(String value) {

    public static Email of(String value) {
        Assert.hasText(value, "Email must not be empty");
        return new Email(value);
    }
}
