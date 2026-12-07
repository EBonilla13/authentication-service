package com.auth.service_authentication.application.ports.out;

import org.springframework.security.core.userdetails.UserDetails;

public interface IJwtService {

    String generateJwt(UserDetails userDetails);
    String extractSubject(String jwt);
    boolean isValidJwt(String jwt);
}
