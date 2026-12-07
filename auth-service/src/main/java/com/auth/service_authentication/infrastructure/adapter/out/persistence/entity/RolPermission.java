package com.auth.service_authentication.infrastructure.adapter.out.persistence.entity;

import lombok.*;

import javax.persistence.*;

@Entity
@Table(name = "roles_permissions")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class RolPermission {

    @EmbeddedId
    private RolPermissionId id;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("rolId")
    @JoinColumn(name = "rol_id", referencedColumnName = "id", nullable = false)
    private Rol rol;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("permissionId")
    @JoinColumn(name = "permission_id", referencedColumnName = "id", nullable = false)
    private Permission permission;

}
