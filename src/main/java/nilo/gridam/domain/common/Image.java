package nilo.gridam.domain.common;

import jakarta.persistence.*;
import lombok.*;
import nilo.gridam.domain.enums.EntityType;

@Entity
@Table(name = "image")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Image extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name="entity_id", nullable = false)
    private Long entityId;

    @Enumerated(EnumType.STRING)
    @Column(name="entity_type", nullable = false)
    private EntityType entityType;

    @Column(name = "explanation", nullable = false, length = 250)
    private String explanation;

    @Column(name = "url", nullable = false, columnDefinition = "TEXT")
    private String url;
}
