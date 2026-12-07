package com.auth.service_authentication.infrastructure.adapter.out.persistence.entity;

import lombok.*;

import javax.persistence.Column;
import javax.persistence.Embeddable;
import java.io.Serializable;

@Embeddable
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class RolPermissionId implements Serializable {

    @Column(name = "rol_id")
    private Integer rolId;

    @Column(name = "permission_id")
    private Integer permissionId;

}
