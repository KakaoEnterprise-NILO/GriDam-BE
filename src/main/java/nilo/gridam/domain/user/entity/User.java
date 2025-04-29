package nilo.gridam.domain.user.entity;

import jakarta.persistence.*;
import lombok.*;
import nilo.gridam.domain.common.BaseEntity;
import nilo.gridam.domain.enums.BanDuration;
import nilo.gridam.domain.enums.SocialType;

import java.util.UUID;

@Entity
@Table(name = "user")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", columnDefinition = "BINARY(16)")
    private UUID id;

    @Column(name = "name", nullable = false, length = 50)
    private String name;

    @Column(name = "login_id", nullable = false, unique = true, length = 100)
    private String loginId;

    @Column(name = "password", nullable = false, length = 200)
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(name = "social_type", nullable = false)
    private SocialType socialType;

    @Column(name = "social_key", nullable = false, length = 100)
    private String socialKey;

    @Column(name = "phone_num", nullable = false, length = 20)
    private String phoneNum;

    @Builder.Default
    @Column(name = "is_premium", nullable = false)
    private boolean isPremium = false;

    @Enumerated(EnumType.STRING)
    @Column(name = "ban_duration")
    @Builder.Default
    private BanDuration banDuration = BanDuration.NONE; // Enum: TEMP / PERMANENT / NONE 등, 기본값 : NONE
}
