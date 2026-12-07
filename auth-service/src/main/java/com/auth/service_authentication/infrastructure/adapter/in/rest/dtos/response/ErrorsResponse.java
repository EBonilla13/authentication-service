package com.auth.service_authentication.infrastructure.adapter.in.rest.dtos.response;

import lombok.Getter;

import java.time.Instant;
import java.util.List;

@Getter
public final class ErrorsResponse {

    private final Instant timeStamp;
    private final Integer status;
    private final String error;
    private final String message;
    private final List<ErrorResponse> details;
    private final String path;

    public ErrorsResponse(Integer status, String error, String message, List<ErrorResponse> details, String path) {
        this.timeStamp = Instant.now();
        this.status = status;
        this.error = error;
        this.message = message;
        this.details = details;
        this.path = path;
    }

}
