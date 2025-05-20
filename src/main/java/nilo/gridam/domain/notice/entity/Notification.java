package nilo.gridam.domain.notice.entity;

import jakarta.persistence.*;
import lombok.*;
import nilo.gridam.domain.common.BaseEntity;
import nilo.gridam.domain.enums.NoticeType;
import nilo.gridam.domain.user.entity.User;

@Entity
@Table(name = "notifications")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Notification extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user; // 사용자

    @Enumerated(EnumType.STRING)
    @Column(name = "notice_type", nullable = false)
    private NoticeType noticeType; // 알림 타입 (예: "FEED", "COMMENT", "FOLLOW" 등)

    @Column(name = "entity_id", nullable = false)
    private Long entityId; // 알림의 대상 ID (예: 피드 ID, 댓글 ID 등)

    @Column(name = "title", length = 30, nullable = false)
    private String title;

    @Column(name = "message", length = 100, nullable = false)
    private String message;

    @Column(name = "checked", nullable = false)
    private boolean checked; // 읽음 여부
}
