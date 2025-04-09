package nilo.gridam.domain.mission.entity;

import jakarta.persistence.*;
import lombok.*;
import nilo.gridam.domain.common.BaseEntity;
import nilo.gridam.domain.enums.Progress;
import nilo.gridam.domain.user.entity.Child;

import java.time.LocalDateTime;

@Entity
@Table(name = "user_mission")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserMission extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @ManyToOne
    @JoinColumn(name = "child_id", nullable = false)
    private Child child;

    @ManyToOne
    @JoinColumn(name = "mission_id", nullable = false)
    private Mission mission;

    @Enumerated(EnumType.STRING)
    @Column(name = "progress", nullable = false)
    private Progress progress;

    @Column(name = "reset_at", nullable = false)
    private LocalDateTime resetAt;
}
