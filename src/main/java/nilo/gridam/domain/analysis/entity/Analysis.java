package nilo.gridam.domain.analysis.entity;

import jakarta.persistence.*;
import lombok.*;
import nilo.gridam.domain.common.BaseEntity;
import nilo.gridam.domain.diary.entity.Diary;

import java.sql.Timestamp;

@Entity
@Table(name = "analysis")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Analysis extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "diary_id", columnDefinition = "BINARY(16)", nullable = false, unique = true)
    private Diary diary;

    @Column(name = "analysis", columnDefinition = "TEXT", nullable = false)
    private String analysis;

}