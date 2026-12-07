package com.auth.service_authentication.infrastructure.adapter.out.persistence.entity;

import lombok.*;

import javax.persistence.*;

@Entity
@Table(name = "users_roles")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class UserRol {

    @EmbeddedId
    private UserRolId id;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("userId")
    @JoinColumn(name = "user_id", referencedColumnName = "id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("rolId")
    @JoinColumn(name = "rol_id", referencedColumnName = "id", nullable = false)
    private Rol rol;
}
