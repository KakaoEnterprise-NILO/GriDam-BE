package nilo.gridam.domain.Community.Entity;

import jakarta.persistence.*;
import lombok.*;
import nilo.gridam.ENUM.ReportCode;
import nilo.gridam.ENUM.ReportStatus;
import nilo.gridam.domain.User.Entity.User;

import java.sql.Timestamp;
import java.util.UUID;

@Entity
@Table(name = "post-report")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PostReport {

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

    @Column(name = "created_at", nullable = false, updatable = false)
    private Timestamp createdAt;

    @Column(name = "updated_at", nullable = false)
    private Timestamp updatedAt;

    @Column(name = "reviewed_at")
    private Timestamp reviewedAt;  // 처리 완료 일시

    @PrePersist
    protected void onCreate() {
        this.createdAt = new Timestamp(System.currentTimeMillis());
        this.updatedAt = this.createdAt;
        this.status = ReportStatus.PENDING;
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = new Timestamp(System.currentTimeMillis());
    }
}
