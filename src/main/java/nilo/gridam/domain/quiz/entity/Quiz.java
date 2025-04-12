package nilo.gridam.domain.quiz.entity;

import jakarta.persistence.*;
import lombok.*;
import nilo.gridam.domain.common.BaseEntity;
import nilo.gridam.domain.Image.entity.Image;
import nilo.gridam.domain.user.entity.User;

@Entity
@Table(name = "quiz")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Quiz extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne
    @JoinColumn(name = "image_id")
    private Image image;

    @ManyToOne
    @JoinColumn(name = "word_id")
    private Word word;
}
