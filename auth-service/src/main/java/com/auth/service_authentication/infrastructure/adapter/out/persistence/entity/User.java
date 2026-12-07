package com.auth.service_authentication.infrastructure.adapter.out.persistence.entity;

import lombok.*;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import java.util.UUID;

@Entity
@Table(name = "users")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode(callSuper = false)
@DynamicUpdate
// Intercepta el delete de JPA y lo convierte a un Update logico
@SQLDelete(sql = "UPDATE users SET is_active = true WHERE id = ?")
// Filtra las busquedas ignorando los reqistros que tengan la clausula
@Where(clause = "is_active = false")
public class User extends Auditable {

    @Id
    @Column(name = "id")
    private UUID id;

    @Column(name = "username", length = 150, nullable = false, unique = true)
    private String username;

    @Column(name = "email", nullable = false, unique = true)
    private String email;

    @Column(name = "user_password", nullable = false)
    private String password;

    @Column(name = "is_active", nullable = false)
    private Boolean isActive;

}
