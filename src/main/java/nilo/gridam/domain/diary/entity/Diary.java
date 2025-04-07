package nilo.gridam.domain.diary.entity;

import jakarta.persistence.*;
import lombok.*;
import nilo.gridam.domain.user.entity.Child;
import nilo.gridam.domain.common.BaseEntity;

import java.util.UUID;

@Entity
@Table(name = "diary")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Diary extends BaseEntity {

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
}
