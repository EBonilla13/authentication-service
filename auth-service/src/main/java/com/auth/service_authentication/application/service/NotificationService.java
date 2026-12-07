package com.auth.service_authentication.application.service;

import com.auth.service_authentication.domain.exceptions.BusinessLogicException;
import com.auth.service_authentication.domain.exceptions.Notification;

public class NotificationService {

    public NotificationService() {}

    public void validation(Notification notification){
        if (notification.hasErrors())
            throw new BusinessLogicException(notification.getBusinessLogicErrors());
    }
}
