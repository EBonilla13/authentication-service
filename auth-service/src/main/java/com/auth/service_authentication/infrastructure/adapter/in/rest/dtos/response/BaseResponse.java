package com.auth.service_authentication.infrastructure.adapter.in.rest.dtos.response;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

@Getter
@ToString
@EqualsAndHashCode
public final class BaseResponse<T> {

    private final Boolean success;
    private final T data;
    private final ErrorsResponse error;

    private BaseResponse(Boolean success, T data, ErrorsResponse error){
        this.success = success;
        this.data = data;
        this.error = error;
    }

    public static <T> BaseResponse<T> success(T data){
        return new BaseResponse<>(true, data, null);
    }

    public static <T> BaseResponse<T> error(ErrorsResponse error){
        return new BaseResponse<>(false, null, error);
    }
}
