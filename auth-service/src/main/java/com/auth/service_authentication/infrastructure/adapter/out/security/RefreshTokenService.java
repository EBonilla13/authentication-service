package com.auth.service_authentication.infrastructure.adapter.out.security;

import com.auth.service_authentication.application.ports.out.IRefreshTokenService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.security.SecureRandom;
import java.util.Base64;

@Component
@RequiredArgsConstructor
public class RefreshTokenService implements IRefreshTokenService {

    private final PasswordEncoder passwordEncoder;

    private static final Base64.Encoder base64Encoder  = Base64.getUrlEncoder().withoutPadding();
    private static final SecureRandom secureRandom = new SecureRandom();

    @Override
    public String generateSimpleToken() {
        byte[] bytes = new byte[32];
        secureRandom.nextBytes(bytes);

        return base64Encoder.encodeToString(bytes);
    }

    @Override
    public String generateEncodedToken(String simpleToken) {
        return passwordEncoder.encode(simpleToken);
    }

    @Override
    public boolean isValidToken(String clientToken, String storeToken) {
        if (!StringUtils.hasText(clientToken) || !StringUtils.hasText(storeToken))
            return  false;

        return passwordEncoder.matches(clientToken, storeToken);
    }
}
