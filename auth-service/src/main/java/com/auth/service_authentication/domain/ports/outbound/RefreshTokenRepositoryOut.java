package com.auth.service_authentication.domain.ports.outbound;


import com.auth.service_authentication.domain.model.RefreshTokenModel;

public interface RefreshTokenRepositoryOut {

    String save(RefreshTokenModel refreshTokenModel);
    String refreshToken(String jwt, String simpleToken);
    void revoke(String jwtToken);
}
