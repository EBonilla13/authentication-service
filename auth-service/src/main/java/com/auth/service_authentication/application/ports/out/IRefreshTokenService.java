package com.auth.service_authentication.application.ports.out;

public interface IRefreshTokenService {

    String generateSimpleToken();
    String generateEncodedToken(String simpleToken);
    boolean isValidToken(String clientToken, String storeToken);

}
