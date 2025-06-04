package nilo.gridam.domain.diary.service;

import lombok.RequiredArgsConstructor;
import nilo.gridam.domain.enums.Emotion;
import nilo.gridam.domain.diary.dto.WordCloudResponseDTO;
import nilo.gridam.domain.user.service.UserService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class WordCloudServiceImpl implements WordCloudService {

    private final EmotionStatService emotionStatService;
    private final UserService userService;
    private final RestTemplate restTemplate;

    @Value("${fast-api.endpoint}")
    private String fastApiEndpoint;

    @Override
    @Scheduled(cron = "0 0 0 * * 0")
    public void generateWordCloudForAllUser() {
        List<UUID> userIds = userService.getAllUserIds();

        for (UUID userId : userIds) {
            try {
                generateWordCloud(userId);
            } catch (Exception e) {
                System.err.println("워드클라우드 생성 실패: " + userId + " - " + e.getMessage());
            }
        }
    }

    @Override
    public WordCloudResponseDTO generateWordCloud(UUID userId) {
        Map<Emotion, Map<String, Integer>> emotionHashtags = emotionStatService.getEmotionHashtags(userId);
        String pythonServerEndpoint = fastApiEndpoint + "/wordcloud";
        
        Map<String, Object> requestData = Map.of(
            "user_id", userId.toString(),
            "tags", emotionHashtags
        );

        return restTemplate.postForObject(
            pythonServerEndpoint,
            requestData,
            WordCloudResponseDTO.class
        );
    }

    @Override
    public WordCloudResponseDTO getWordCloud(UUID userId) {
        String pythonServerEndpoint = fastApiEndpoint + "/wordcloud/" + userId;
        return restTemplate.getForObject(
            pythonServerEndpoint,
            WordCloudResponseDTO.class
        );
    }
} 