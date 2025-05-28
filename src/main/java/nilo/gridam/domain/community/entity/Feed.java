package nilo.gridam.domain.community.entity;

import jakarta.persistence.*;
import lombok.*;
import nilo.gridam.domain.diary.entity.EmotionCard;
import nilo.gridam.domain.user.entity.User;
import nilo.gridam.domain.common.BaseEntity;

@Entity
@Table(name = "feed")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Feed extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", columnDefinition = "BINARY(16)", nullable = false)
    private User user;

    @Column(name = "content", length = 300, nullable = false)
    private String content;
    
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "emotion_card_id", nullable = false)
    private EmotionCard emotionCard;

    @Column(name = "is_public", nullable = false)
    private boolean isPublic;
}
