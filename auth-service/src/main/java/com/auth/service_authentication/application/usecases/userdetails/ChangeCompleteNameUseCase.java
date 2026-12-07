package com.auth.service_authentication.application.usecases.userdetails;

import com.auth.service_authentication.application.dtos.in.userdetails.ChangeNamesDtoIn;
import com.auth.service_authentication.application.ports.in.userdetails.IChangeCompleteNameUseCase;
import com.auth.service_authentication.application.service.IdService;
import com.auth.service_authentication.application.service.NotificationService;
import com.auth.service_authentication.domain.exceptions.Notification;
import com.auth.service_authentication.domain.model.UserDetailsModel;
import com.auth.service_authentication.domain.ports.outbound.UserDetailsRepositoryOut;

import java.util.Map;
import java.util.UUID;

public class ChangeCompleteNameUseCase implements IChangeCompleteNameUseCase {

    private final UserDetailsRepositoryOut userDetailsRepositoryOut;
    private final NotificationService notificationService;
    private final IdService idService;

    public ChangeCompleteNameUseCase(UserDetailsRepositoryOut userDetailsRepositoryOut,
                                     NotificationService notificationService,
                                     IdService idService) {
        this.userDetailsRepositoryOut = userDetailsRepositoryOut;
        this.notificationService = notificationService;
        this.idService = idService;
    }

    @Override
    public void execute(UUID id, ChangeNamesDtoIn changeNamesDtoIn) {

        this.idService.validation(id);

        Notification notification = new Notification();

        Map<String, String> validCompleteName = UserDetailsModel.validateCompleteName(changeNamesDtoIn.getName(), changeNamesDtoIn.getLastName(), notification);

        this.notificationService.validation(notification);

        this.userDetailsRepositoryOut.changeNames(id, validCompleteName.get("name"), validCompleteName.get("lastName"));
    }
}
