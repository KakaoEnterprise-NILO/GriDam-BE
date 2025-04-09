package nilo.gridam.domain.badge.entity;

import jakarta.persistence.*;
import lombok.*;
import nilo.gridam.domain.common.BaseEntity;
import nilo.gridam.domain.community.entity.Comment;
import nilo.gridam.domain.community.entity.Post;
import nilo.gridam.domain.enums.EventType;
import nilo.gridam.domain.user.entity.User;

@Entity
@Table(name = "badge")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Badge extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @Column(name = "explanation", nullable = false, length = 250)
    private String explanation;

    @Column(name = "icon_url", nullable = false, columnDefinition = "TEXT")
    private String iconUrl;

    @Enumerated(EnumType.STRING)
    @Column(name = "event_type", nullable = false)
    private EventType eventType;

    @Column(name = "target_count", nullable = false, length = 30)
    private Integer targetCount;

    @Column(name = "interval_days")
    private Integer intervalDays;
}
