package nilo.gridam.domain.quiz.entity;

import jakarta.persistence.*;
import lombok.*;
import nilo.gridam.domain.common.BaseEntity;
import nilo.gridam.domain.user.entity.Child;
import nilo.gridam.domain.user.entity.User;

import java.awt.dnd.DragGestureEvent;

@Entity
@Table(name = "user_quiz")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserQuiz extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @ManyToOne
    @JoinColumn(name = "child_id", nullable = false)
    private Child child;

    //@ManyToOne
    //@JoinColumn(name = "drawing_id", nullable = false)
    //private Drawing drawing;
}
