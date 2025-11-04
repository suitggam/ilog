package com.ssafy.auth.domain.model.aggregate;

import com.ssafy.auth.domain.model.enums.Provider;
import com.ssafy.auth.domain.model.vo.Email;
import com.ssafy.auth.domain.model.vo.Id;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class User {

    public static User oauth2SignUp(String email, String provider, String providerId) {
        return new User(Id.of(0L), Email.of(email), Provider.valueOf(provider.toUpperCase()), providerId);
    }

    public static User fromDb(
            Id id,
            Email email,
            Provider provider,
            String providerId) {
        return new User(id, email, provider, providerId);
    }

    private Id id;

    private Email email;
    private Provider provider = Provider.GOOGLE;
    private String providerId;
}
