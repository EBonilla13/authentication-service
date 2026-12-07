package com.auth.service_authentication.domain.exceptions;

import java.util.ArrayList;
import java.util.List;

public class Notification {
    // The Notifications class is used to handle errors in the domain layer, applying the Notification pattern.
    private final List<BusinessLogicError> businessLogicErrors = new ArrayList<>();

    public Notification(){}

    public void addError(BusinessLogicError businessLogicError){
        this.businessLogicErrors.add(businessLogicError);
    }

    public Boolean hasErrors(){
        return !this.businessLogicErrors.isEmpty();
    }

    public List<BusinessLogicError> getBusinessLogicErrors(){
        return List.copyOf(this.businessLogicErrors);
    }

}
