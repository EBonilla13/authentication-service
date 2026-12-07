package com.auth.service_authentication.infrastructure.adapter.out.persistence.entity;

import lombok.*;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

import javax.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "user_details")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode(callSuper = false)
@SQLDelete(sql = "UPDATE user_details SET is_active = true WHERE user_id = ?")
@Where(clause = "is_active = false")
public class UserDetails extends Auditable{

    @Id
    @Column(name = "user_id")
    private UUID userId;

    @Column(name = "user_name", length = 200, nullable = false)
    private String name;

    @Column(name = "last_name", length = 200, nullable = false)
    private String lastName;

    @Column(name = "age", nullable = false)
    private Short age;

    @Column(name = "is_active", nullable = false)
    private Boolean isActive;

    @OneToOne(fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    @MapsId
    @JoinColumn(name = "user_id", referencedColumnName = "id", nullable = false)
    private User user;

}
