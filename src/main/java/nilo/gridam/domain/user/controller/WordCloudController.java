package nilo.gridam.domain.user.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import nilo.gridam.domain.user.Service.EmotionStatService;
import nilo.gridam.domain.user.Service.UserService;
import nilo.gridam.domain.user.dto.WordCloudResponseDTO;
import nilo.gridam.global.auth.util.SecurityUtil;
import org.springframework.http.ResponseEntity;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import org.springframework.scheduling.annotation.EnableScheduling;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/word-cloud")
@RequiredArgsConstructor
@Tag(name = "word-cloud", description = "워드 클라우드 관련 API입니다.")
public class WordCloudController {

    private final EmotionStatService emotionStatService;
    private final UserService userService;
    private final RestTemplate restTemplate;
    private final SecurityUtil securityUtil;
    private final String PYTHON_SERVER_URL = "http://localhost:8000"; // Python 서버 URL

    @Scheduled(cron = "0 0 0 * * 0") // 매주 일요일 0시(자정)에 실행
    public void generateWordCloudForAllUser(){
        List<UUID> userIds = userService.getAllUserIds();

        for(UUID userId : userIds){
            try{
                generateWordCloud(userId);
            } catch (Exception e){
                System.err.println("워드클라우드 생성 실패: " + userId + " - " + e.getMessage());
            }
        }
    }

    @PostMapping("/generate/{userId}")
    @Operation(summary = "워드 클라우드 생성", description = "워드 클라우드를 생성하고 저장합니다.")
    // Scheduler 에만 사용되는 API 로, 외부에서 호출할 수 없습니다. (따라서 SecurityUtil 사용 안함)
    public ResponseEntity<WordCloudResponseDTO> generateWordCloud(@PathVariable UUID userId) {
        // 감정별 해시태그 데이터 조회
        Map<String, Map<String, Integer>> emotionHashtags = emotionStatService.getEmotionHashtags(userId);

        // Python 서버로 데이터 전송
        String pythonServerEndpoint = PYTHON_SERVER_URL + "/wordcloud";
        
        // 요청 데이터 구성
        Map<String, Object> requestData = Map.of(
            "user_id", userId.toString(),
            "tags", emotionHashtags
        );

        // Python 서버로 POST 요청
        WordCloudResponseDTO response = restTemplate.postForObject(
            pythonServerEndpoint,
            requestData,
            WordCloudResponseDTO.class
        );

        return ResponseEntity.ok(response);
    }

    @GetMapping("")
    @Operation(summary = "워드 클라우드 불러오기", description = "사용자의 워드 클라우드를 가져옵니다.")
    public ResponseEntity<WordCloudResponseDTO> getWordCloud() {
        UUID userId = securityUtil.getCurrentUserId();
        String pythonServerEndpoint = PYTHON_SERVER_URL + "/wordcloud/" + userId;
        
        WordCloudResponseDTO response = restTemplate.getForObject(
            pythonServerEndpoint,
            WordCloudResponseDTO.class
        );

        return ResponseEntity.ok(response);
    }
} 