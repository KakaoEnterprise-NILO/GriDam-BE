package nilo.gridam.domain.Image.entity;

import jakarta.persistence.*;
import lombok.*;
import nilo.gridam.domain.common.BaseEntity;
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

    @Column(name="entity_id", nullable = true)
    private String entityId;

    @Enumerated(EnumType.STRING)
    @Column(name="entity_type", nullable = true)
    private EntityType entityType;

    @Column(name = "explanation", nullable = false, length = 250)
    private String explanation;

    @Column(name = "url", nullable = false, columnDefinition = "TEXT")
    private String url;

    public void assignToEntity(String entityId, EntityType entityType) {
        this.entityId = entityId;
        this.entityType = entityType;
    }
}
