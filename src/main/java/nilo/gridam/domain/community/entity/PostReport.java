package nilo.gridam.domain.community.entity;

import jakarta.persistence.*;
import lombok.*;
import nilo.gridam.ENUM.ReportCode;
import nilo.gridam.ENUM.ReportStatus;
import nilo.gridam.domain.common.BaseEntity;
import nilo.gridam.domain.user.entity.User;

import java.sql.Timestamp;

@Entity
@Table(name = "post-report")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PostReport extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "reporter_id", nullable = false, columnDefinition = "BINARY(16)")
    private User reporter;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "post_id", columnDefinition = "BINARY(16)", nullable = false)
    private Post post;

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
