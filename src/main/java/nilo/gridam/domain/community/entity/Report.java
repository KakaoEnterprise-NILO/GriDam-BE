package nilo.gridam.domain.community.entity;

import jakarta.persistence.*;
import lombok.*;
import nilo.gridam.domain.enums.ReportCode;
import nilo.gridam.domain.enums.ReportStatus;

import nilo.gridam.domain.common.BaseEntity;
import nilo.gridam.domain.enums.ReportTargetType;
import nilo.gridam.domain.user.entity.User;
import org.hibernate.tool.schema.TargetType;

import java.sql.Timestamp;
import java.time.LocalDateTime;

@Entity
@Table(name = "report")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Report extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "reporter_id", nullable = false, columnDefinition = "BINARY(16)")
    private User reporter;

    @Column(name = "target_id", nullable = false)
    private Long targetId;

    @Enumerated(EnumType.STRING)
    @Column(name = "target_type", nullable = false)
    private ReportTargetType targetType;  // 신고 대상 (FEED, COMMENT)

    @Enumerated(EnumType.STRING)
    @Column(name = "reason_code", nullable = false)
    private ReportCode reasonCode;  // 사유 코드 (SPAM, ABUSE 등)

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private ReportStatus status;

    @Column(name = "reviewed_at")
    private LocalDateTime reviewedAt;  // 처리 완료 일시

    @PrePersist
    protected void onCreate() {
        this.status = ReportStatus.PENDING;
    }
}