package com.auth.service_authentication.infrastructure.adapter.in.rest.handler;

import com.auth.service_authentication.domain.exceptions.*;
import com.auth.service_authentication.infrastructure.adapter.in.rest.dtos.response.BaseResponse;
import com.auth.service_authentication.infrastructure.adapter.in.rest.dtos.response.ErrorResponse;
import com.auth.service_authentication.infrastructure.adapter.in.rest.dtos.response.ErrorsResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import javax.validation.ConstraintViolationException;
import java.util.List;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private final String DEFAULT_MSG = "Validation errors";

    // Handler to DTO validations
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<BaseResponse<ErrorsResponse>> handleMethodArgumentNotValidException(
            MethodArgumentNotValidException ex, WebRequest webRequest){

        List<ErrorResponse> list = ex.getFieldErrors()
                .stream()
                .map(fieldError -> new ErrorResponse(
                        fieldError.getField(),
                        fieldError.getDefaultMessage()
                ))
                .collect(Collectors.toList());

        return responseError(HttpStatus.BAD_REQUEST, DEFAULT_MSG, list, webRequest);
    }

    // Controller validation handler
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<BaseResponse<ErrorsResponse>> handleMethodArgumentTypeMismatchException(
            MethodArgumentTypeMismatchException ex, WebRequest webRequest){

        String message = String.format("Value %s is invalid, field %s is required", ex.getValue(), ex.getName());

        return responseError(HttpStatus.BAD_REQUEST, message, webRequest);
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<BaseResponse<ErrorsResponse>> handleConstraintViolationException(
            ConstraintViolationException ex, WebRequest webRequest){

        List<ErrorResponse> list = ex.getConstraintViolations()
                .stream()
                .map(ErrorResponse::new)
                .collect(Collectors.toList());

        return responseError(HttpStatus.BAD_REQUEST, DEFAULT_MSG, list, webRequest);
    }

    // Validation handler @RequestParam
    @ExceptionHandler(MissingServletRequestParameterException.class)
    public ResponseEntity<BaseResponse<ErrorsResponse>> handleMissingServletRequestParameterException(
        MissingServletRequestParameterException ex, WebRequest webRequest ){

        String message = String.format("%s : %s", ex.getParameterName(), ex.getMessage());

        return responseError(HttpStatus.BAD_REQUEST, message, webRequest);
    }

    // Domain Validations
    @ExceptionHandler(BusinessLogicException.class)
    public ResponseEntity<BaseResponse<ErrorsResponse>> handleBusinessLogicException(
            BusinessLogicException ex, WebRequest webRequest){

        List<ErrorResponse> list = ex.getErrors()
                .stream()
                .map(err -> new ErrorResponse(
                        err.getField(),
                        err.getMessage()
                ))
                .collect(Collectors.toList());

        return responseError(HttpStatus.BAD_REQUEST, DEFAULT_MSG, list, webRequest);
    }

    @ExceptionHandler(IdNullException.class)
    public ResponseEntity<BaseResponse<ErrorsResponse>> handleIdNullException(
            IdNullException ex, WebRequest webRequest){

        return responseError(HttpStatus.BAD_REQUEST, ex.getMessage(), webRequest);
    }

    @ExceptionHandler(DifferentPasswordsException.class)
    public ResponseEntity<BaseResponse<ErrorsResponse>> handleDifferentPasswordException(
            DifferentPasswordsException ex, WebRequest webRequest){

        return responseError(HttpStatus.BAD_REQUEST, ex.getLocalizedMessage(), webRequest);
    }

    @ExceptionHandler(DuplicateValueException.class)
    public ResponseEntity<BaseResponse<ErrorsResponse>> handleDuplicateValueException(
            DuplicateValueException ex, WebRequest webRequest){

        return responseError(HttpStatus.BAD_REQUEST, ex.getLocalizedMessage(), webRequest);
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<BaseResponse<ErrorsResponse>> handleResourceNotFoundException(
            ResourceNotFoundException ex, WebRequest webRequest){

        return responseError(HttpStatus.BAD_REQUEST, ex.getLocalizedMessage(), webRequest);
    }

    @ExceptionHandler(SameValueException.class)
    public ResponseEntity<BaseResponse<ErrorsResponse>> handleSameValueException(
            SameValueException ex, WebRequest webRequest){

        return responseError(HttpStatus.BAD_REQUEST, ex.getLocalizedMessage(), webRequest);
    }

    private ResponseEntity<BaseResponse<ErrorsResponse>> responseError(
            HttpStatus httpStatus, String msg, WebRequest webRequest){
        return ResponseEntity.status(httpStatus).body(
                BaseResponse.error(
                        errorsResponse(httpStatus, msg, null, webRequest)
                )
        );
    }

    private ResponseEntity<BaseResponse<ErrorsResponse>> responseError(
            HttpStatus httpStatus, String msg, List<ErrorResponse> list, WebRequest webRequest){
        return ResponseEntity.status(httpStatus).body(
                BaseResponse.error(
                        errorsResponse(httpStatus, msg, list, webRequest)
                        )
        );
    }
    private ErrorsResponse errorsResponse(
            HttpStatus httpStatus, String msg, List<ErrorResponse> list, WebRequest webRequest){
        return new ErrorsResponse(
                httpStatus.value(),
                httpStatus.toString(),
                msg,
                list,
                webRequest.getDescription(false).replace("url=", "")
        );
    }
}
