package com.auth.service_authentication.domain.model;

import com.auth.service_authentication.domain.exceptions.Notification;
import com.auth.service_authentication.domain.model.valueObjects.Age;
import com.auth.service_authentication.domain.model.valueObjects.ForeignKeyUUID;
import com.auth.service_authentication.domain.model.valueObjects.Text;

import java.util.*;

public final class UserDetailsModel {

    private final UUID userId;
    private final String userName;
    private final String lastName;
    private final Short age;
    private final Boolean isActive;

    private UserDetailsModel(UUID userId, String userName, String lastName,
                             Short age, Boolean isActive){
        this.userId = userId;
        this.userName = userName;
        this.lastName = lastName;
        this.age = age;
        this.isActive = isActive;
    }

    public static UserDetailsModel restore(UUID userId, String userName, String lastName,
                                           Short age, Boolean isActive){
        return new UserDetailsModel(userId, userName, lastName, age, isActive);
    }

    public static UserDetailsModel create(UUID userId, String userName, String lastName, Short age,
                                          Notification notification){
            Short minAge = 21, maxAge = 60;

            Optional<ForeignKeyUUID> validUserId = ForeignKeyUUID.validate(userId, "User ID", notification);
            Optional<Text> validUserName = Text.validate(userName, "User name", 200, notification);
            Optional<Text> valisLastName = Text.validate(lastName, "Last name", 200, notification);
            Optional<Age> validAge = Age.create(age, "Age user", minAge, maxAge, notification);
            Boolean isActive = true;

            if (notification.hasErrors())
                return null;

            return new UserDetailsModel(validUserId.get().getValue(), validUserName.get().getValue(),
                    valisLastName.get().getValue(), validAge.get().getValue(), isActive);
    }

    public static Map<String, String> validateCompleteName(String name, String lastName, Notification notification){
        Optional<Text> validName = Text.validate(name, "User name", 200, notification);
        Optional<Text> validLastName = Text.validate(lastName, "Last name", 200, notification);

        if (notification.hasErrors())
            return null;

        Map<String, String> validCompleteName = new HashMap<>();
        validCompleteName.put("name", validName.get().getValue());
        validCompleteName.put("lastName", validLastName.get().getValue());

        return validCompleteName;
    }

    public static Short validAge(Short value, Notification notification){
        Optional<Age> validAge = Age.create(value, "Age", notification);

        if (validAge.isEmpty() && notification.hasErrors())
            return null;

        return validAge.get().getValue();
    }

    public UUID getUserId() {
        return userId;
    }

    public String getUserName() {
        return userName;
    }

    public String getLastName() {
        return lastName;
    }

    public Short getAge() {
        return age;
    }

    public Boolean getActive() {
        return isActive;
    }

    @Override
    public String toString() {
        return "UserDetailsModel{" +
                "userId=" + userId +
                ", userName='" + userName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", age=" + age +
                ", isActive=" + isActive +
                '}';
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        UserDetailsModel that = (UserDetailsModel) object;
        return Objects.equals(userId, that.userId) && Objects.equals(userName, that.userName)
                && Objects.equals(lastName, that.lastName) && Objects.equals(age, that.age)
                && Objects.equals(isActive, that.isActive);
    }

    @Override
    public int hashCode() {
        return Objects.hash(userId, userName, lastName, age, isActive);
    }
}
