package com.auth.service_authentication.infrastructure.adapter.out.persistence.entity;

import lombok.*;

import javax.persistence.*;

@Entity
@Table(name = "permissions")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class Permission {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @Column(name = "name_permission", length = 125, nullable = false, unique = true)
    private String name;

}
