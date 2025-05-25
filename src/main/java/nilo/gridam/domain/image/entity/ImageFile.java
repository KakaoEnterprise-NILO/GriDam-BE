package nilo.gridam.domain.image.entity;

import jakarta.persistence.*;
import lombok.*;
import nilo.gridam.domain.common.BaseEntity;
import nilo.gridam.domain.enums.Emotion;
import nilo.gridam.domain.enums.ImageSource;
import nilo.gridam.domain.enums.ImageType;
import nilo.gridam.domain.enums.Keyword;

@Entity
@Table(name = "image_file")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ImageFile extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Setter
    @Column(name = "url", nullable = false, columnDefinition = "TEXT")
    private String url;

    @Enumerated(EnumType.STRING)
    private ImageType imageType; // ORIGINAL or CARD

    @Enumerated(EnumType.STRING)
    @Column(name = "emotion", nullable = false)
    private Emotion emotionTag;

    @Enumerated(EnumType.STRING)
    @Column(name = "keyword", nullable = false)
    private Keyword keyword;

    //중복 방지용 API ID
    @Column(name = "api_image_id", nullable = false)
    private String apiImageId;

    //이미지 데이터 소스 사이트
    @Enumerated(EnumType.STRING)
    @Column(name = "image_source", nullable = false)
    private ImageSource imageSource;

}
