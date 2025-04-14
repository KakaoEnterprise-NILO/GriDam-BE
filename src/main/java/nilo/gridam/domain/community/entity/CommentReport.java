package nilo.gridam.domain.community.entity;

import jakarta.persistence.*;
import lombok.*;
import nilo.gridam.domain.enums.ReportCode;
import nilo.gridam.domain.enums.ReportStatus;
import nilo.gridam.domain.user.entity.User;
import nilo.gridam.domain.common.BaseEntity;

import java.sql.Timestamp;

@Entity
@Table(name = "comment_report")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CommentReport extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "reporter_id", nullable = false, columnDefinition = "BINARY(16)")
    private User reporter;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "comment_id", nullable = false)
    private Comment comment;

    @Enumerated(EnumType.STRING)
    @Column(name = "reason_code", nullable = false)
    private ReportCode reasonCode;  // 사유 코드 (SPAM, ABUSE 등)

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private ReportStatus status;

    @Column(name = "reviewed_at")
    private Timestamp reviewedAt;  // 처리 완료 일시

    @PrePersist
    protected void onCreate() {
        this.status = ReportStatus.PENDING;
    }
}
