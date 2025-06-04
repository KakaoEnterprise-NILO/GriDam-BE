package nilo.gridam.domain.diary.entity;

import jakarta.persistence.*;
import lombok.*;
import nilo.gridam.domain.common.BaseEntity;
import nilo.gridam.domain.community.entity.Feed;
import nilo.gridam.domain.enums.Emotion;
import nilo.gridam.domain.image.entity.ImageFile;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "emotion_card")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmotionCard extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @OneToOne(mappedBy = "emotionCard")
    private Feed feed;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "diary_id", columnDefinition = "BINARY(16)", nullable = false, unique = true)
    private Diary diary;

    @OneToOne(fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "original_image_id", nullable = false)
    private ImageFile originalImage;

    @Column(name = "card_image_url", nullable = false, length = 512)
    private String cardImageUrl;

    @Enumerated(EnumType.STRING)
    @Column(name = "emotion", nullable = false)
    private Emotion emotion;

    @Column(name = "phrase", length = 100, nullable = false)
    private String phrase;

    @Column(name = "source", length = 100, nullable = false)
    private String source;

    @Builder.Default
    @OneToMany(mappedBy = "emotionCard", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Hashtag> hashtags = new ArrayList<>();
}
