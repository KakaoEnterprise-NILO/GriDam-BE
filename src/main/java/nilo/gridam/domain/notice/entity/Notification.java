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
public class Notification extends BaseEntity { // 피드 반응, 댓글 작성, 댓글 좋아요, 팔로우 신청
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user; // 알림을 받은 사용자

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User actor; // 알림을 발생시킨 사용자 (ex. 댓글 단 사람, 팔로우 한 사람 등)

    @Enumerated(EnumType.STRING)
    @Column(name = "notice_type", nullable = false)
    private NoticeType noticeType; // 알림 타입 (예: "FEED", "COMMENT", "FOLLOW" 등)

    @Column(name = "entity_id", nullable = false)
    private Long entityId; // 알림의 대상 ID (예: 피드 ID, 댓글 ID 등)

    @Column(name = "action_detail", nullable = false)
    private String actionDetail; // 알림의 세부 내용 (예: "댓글 작성", "댓글 좋아요" 등)

    @Column(name = "title", length = 30, nullable = false)
    private String title;

    @Column(name = "message", length = 30)
    private String message;

    @Column(name = "image_url")
    private String imageUrl; // 알림에 포함된 이미지 URL

    @Column(name = "checked", nullable = false)
    private boolean checked; // 읽음 여부
}
