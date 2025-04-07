package nilo.gridam.domain.user.entity;

import jakarta.persistence.*;
import lombok.*;
import nilo.gridam.domain.common.BaseEntity;

import java.util.List;

@Entity
@Table(name = "family")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Family extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @OneToOne
    @JoinColumn(name = "parent_id", columnDefinition = "BINARY(16)", nullable = false)
    private User parent;

    @Column(name = "code", nullable = false, unique = true, length = 6)
    private String code;

    @OneToMany(mappedBy = "family", cascade = CascadeType.ALL)
    private List<Child> children;
}
