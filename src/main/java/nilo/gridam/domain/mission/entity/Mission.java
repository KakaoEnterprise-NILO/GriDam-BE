package nilo.gridam.domain.mission.entity;

import jakarta.persistence.*;
import lombok.*;
import nilo.gridam.domain.common.BaseEntity;
import nilo.gridam.domain.common.Image;
import nilo.gridam.domain.enums.EventType;
import nilo.gridam.domain.user.entity.User;

@Entity
@Table(name = "mission")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Mission extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "title", nullable = false, length=55)
    private String title;

    @Column(name = "description", nullable = false, length=255)
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(name = "event_type", nullable = false)
    private EventType eventType;

    @Column(name = "target_count", nullable = false)
    private Long targetCount;

    @Column(name = "interval_days", nullable = true)
    private Long intervalDays;

    @Builder.Default
    @Column(name = "is_repeatable", nullable = true)
    private Boolean isRepeatable = false;
}
