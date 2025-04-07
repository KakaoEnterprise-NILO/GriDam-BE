package nilo.gridam.domain.user.entity;

import jakarta.persistence.*;
import lombok.*;
import nilo.gridam.ENUM.BanDuration;
import nilo.gridam.ENUM.Role;
import nilo.gridam.domain.common.BaseEntity;
import org.hibernate.annotations.GenericGenerator;

import java.util.UUID;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User extends BaseEntity {

    @Id
    @GeneratedValue(generator = "uuid2")
    @GenericGenerator(name = "uuid2", strategy = "uuid2")
    @Column(name = "id", columnDefinition = "BINARY(16)")
    private UUID id;

    @Column(name = "name", nullable = false, length = 50)
    private String name;

    @Column(name = "userID", nullable = false, unique = true, length = 100)
    private String userID;

    @Column(name = "password", nullable = false, length = 200)
    private String password;

    @Column(name = "phone_num", nullable = false, length = 50)
    private String phoneNum;

    @Enumerated(EnumType.STRING)
    @Column(name = "ROLE", nullable = false)
    private Role role; // Enum: PARENT / CHILD

    @Column(name = "image_id")
    private Long imageId;

    @Column(name = "is_premium", nullable = false)
    private boolean isPremium = false;

    @Enumerated(EnumType.STRING)
    @Column(name = "ban_duration")
    private BanDuration banDuration = BanDuration.NONE; // Enum: TEMP / PERMANENT / NONE 등, 기본값 : NONE
}
