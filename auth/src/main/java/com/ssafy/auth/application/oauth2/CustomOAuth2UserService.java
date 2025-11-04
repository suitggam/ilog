package com.ssafy.auth.application.oauth2;

import com.ssafy.auth.application.command.AuthCommandFacade;
import com.ssafy.auth.domain.model.aggregate.User;
import com.ssafy.auth.domain.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserService;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CustomOAuth2UserService implements OAuth2UserService<OAuth2UserRequest, OAuth2User> {

    private final AuthCommandFacade authCommandFacade;
    private final UserRepository userRepository;

    @Override
    public OAuth2User loadUser(OAuth2UserRequest userRequest) throws OAuth2AuthenticationException {
        OAuth2UserService<OAuth2UserRequest, OAuth2User> delegate = new DefaultOAuth2UserService();
        OAuth2User oAuth2User = delegate.loadUser(userRequest);

        String registrationId = userRequest.getClientRegistration().getRegistrationId();
        String userNameAttributeName = userRequest.getClientRegistration().getProviderDetails().getUserInfoEndpoint()
                .getUserNameAttributeName();

        OAuth2Attribute oAuth2Attribute = OAuth2Attribute.of(registrationId, userNameAttributeName,
                oAuth2User.getAttributes());

        String email = oAuth2Attribute.getEmail();
        String provider = oAuth2Attribute.getProvider();
        String providerId = oAuth2Attribute.getProviderId();
        String name = oAuth2Attribute.getName();
        String picture = oAuth2Attribute.getPicture();

        Optional<User> existingUser = userRepository.findByProviderAndProviderId(provider, providerId);
        User user;

        if (existingUser.isPresent()) {
            user = existingUser.get();
        } else {
            user = authCommandFacade.createUser(email, provider, providerId, name, picture);
        }

        return new PrincipalDetails(user, oAuth2User.getAttributes(), userNameAttributeName);
    }
}
