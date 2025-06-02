package nilo.gridam.domain.diary.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import nilo.gridam.domain.enums.Emotion;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Document(collection = "daily_emotion_stat")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmotionStat {

    @Id
    private String id;

    private UUID userId;

    private LocalDate date;

    private String day;

    private Map<Emotion, Double> emotion;

    private List<String> hashtag;

    private String keyword;
}


