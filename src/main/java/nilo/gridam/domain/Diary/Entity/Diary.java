package nilo.gridam.domain.Diary.Entity;

import jakarta.persistence.*;
import lombok.*;
import nilo.gridam.domain.User.Entity.Child;

import java.sql.Timestamp;
import java.util.UUID;

@Entity
@Table(name = "diary")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Diary {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", columnDefinition = "BINARY(16)")
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "child_id", columnDefinition = "BINARY(16)", nullable = false)
    private Child child;

    /**현재 image 테이블에 연결을 하지 않은 상태 */
    @Column(name = "image_id", columnDefinition = "BINARY(16)", nullable = false)
    private UUID imageId;

    @Column(name = "content", columnDefinition = "TEXT")
    private String content;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Timestamp createdAt;

    @Column(name = "updated_at", nullable = false)
    private Timestamp updatedAt;

    @PrePersist
    protected void onCreate() {
        this.createdAt = new Timestamp(System.currentTimeMillis());
        this.updatedAt = this.createdAt;
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = new Timestamp(System.currentTimeMillis());
    }
}
