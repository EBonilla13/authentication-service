package com.auth.service_authentication.infrastructure.adapter.out.persistence.entity;

import lombok.*;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

import javax.persistence.*;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "refresh_token")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@SQLDelete(sql = "UPDATE refresh_token SET is_revoked = true WHERE user_id = ?")
@Where(clause = "is_revoked = false")
public class RefreshToken extends Auditable {

    @Id
    @Column(name = "id")
    private UUID id;

    @Column(name = "token_hash", nullable = false, unique = true)
    private String tokenHash;

    @Column(name = "expiration_date", nullable = false)
    private Instant expirationDate;

    @Column(name = "is_revoked", nullable = false)
    private Boolean isRevoked;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", referencedColumnName = "id", nullable = false)
    private User user;

}
