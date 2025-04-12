package nilo.gridam.domain.diary.entity;

import jakarta.persistence.*;
import lombok.*;
import nilo.gridam.domain.Image.entity.Image;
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

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "image_id", nullable = false)
    private Image image;

    @Column(name = "content", columnDefinition = "TEXT")
    private String content;

    // 일기 수정 함수
    public void updateDiary(String content, Image image) {
        this.content = content;
        this.image = image;
    }
}
