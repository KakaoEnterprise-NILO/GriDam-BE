package nilo.gridam.domain.diary.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import nilo.gridam.domain.enums.Emotion;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmotionStatRequestDto {
    private LocalDate date;
    private String day;
    private Map<Emotion, Double> emotion;
    private List<String> hashtag;
    private String keyword;
}

