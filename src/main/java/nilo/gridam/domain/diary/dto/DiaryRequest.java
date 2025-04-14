package nilo.gridam.domain.diary.dto;

import lombok.*;

import java.util.List;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DiaryRequest {
    private UUID childId;
    private Long imageId;
    private String content;
} 