package com.auth.service_authentication.application.service;

import com.auth.service_authentication.domain.exceptions.IdNullException;
import com.auth.service_authentication.domain.exceptions.NegativeIdException;

import java.util.UUID;

public class IdService {

    public IdService() {}

    public void validation(UUID value){
        if (value == null)
            throw new IdNullException("Id must not be null");
    }

    public void validation(Integer value){
        if (value == null)
            throw new IdNullException("Id must not be null");
        else if (value < 0) {
            throw new NegativeIdException("Id cannot be negative number");
        }
    }

}
