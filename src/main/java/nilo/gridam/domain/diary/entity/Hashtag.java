package nilo.gridam.domain.diary.entity;

import jakarta.persistence.*;
import lombok.*;
import nilo.gridam.domain.common.BaseEntity;
import nilo.gridam.domain.enums.Emotion;
import nilo.gridam.domain.image.entity.Image;

@Entity
@Table(name = "hashtag")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Hashtag extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "emotion_card_id", nullable = false)
    private EmotionCard emotionCard;

    @Column(name = "tag_name", length = 10, nullable = false)
    private String tagName;
}
