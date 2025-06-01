package nilo.gridam.domain.diary.util;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import nilo.gridam.domain.diary.code.DiaryErrorStatus;
import nilo.gridam.domain.diary.entity.Diary;
import nilo.gridam.domain.diary.repository.DiaryRepository;
import nilo.gridam.domain.diary.service.DiaryService;
import nilo.gridam.global.exception.RestApiException;
import org.apache.commons.codec.binary.Base64;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.UUID;

@Slf4j
@Component
@RequiredArgsConstructor
public class DiaryKafkaConsumer {

    private final ObjectMapper objectMapper;
    private final DiaryRepository diaryRepository;
    private final DiaryService diaryService;

    @KafkaListener(topics = "mysqlserver_v2.gridam.diary", groupId = "diary-consumer-group")
    public void consume(String message) {
        try {
            log.info("📦 Kafka 수신 메시지 원문: {}", message);

            JsonNode root = objectMapper.readTree(message);
            JsonNode payload = root.path("payload");

            if (payload.isMissingNode() || payload.isNull()) {
                log.warn("❗️ payload 누락 또는 null, 메시지 무시");
                return;
            }

            JsonNode after = payload.path("after");

            if (after.isMissingNode() || after.isNull()) {
                log.info("⏭️ after가 null이므로 삭제 혹은 무시할 이벤트, 건너뜀");
                return;
            }

            JsonNode idNode = after.get("id");
            if (idNode == null || idNode.isNull()) {
                log.warn("⚠️ after.id 필드 없음, 메시지 무시");
                return;
            }

            String encodedId = idNode.asText();
            UUID diaryId;
            try {
                diaryId = uuidFromBase64(encodedId);
            } catch (IllegalArgumentException e) {
                log.error("🧨 ID Base64 디코딩 실패: {}", encodedId, e);
                return;
            }

            Optional<Diary> diaryOpt = diaryRepository.findById(diaryId);
            if (diaryOpt.isEmpty()) {
                log.warn("⛔️ DB에 존재하지 않는 Diary ID: {}", diaryId);
                return;
            }

            log.info("✅ Diary 변경 감지: {}", diaryId);
            diaryService.generateCard(diaryOpt.get());
            log.info("🎉 감정 카드 생성 완료: {}", diaryId);

        } catch (Exception e) {
            log.error("❌ Kafka 메시지 처리 중 예외 발생", e);
        }
    }

    private UUID uuidFromBase64(String base64) {
        byte[] decoded = Base64.decodeBase64(base64);
        if (decoded.length != 16) {
            throw new IllegalArgumentException("Invalid Base64 UUID length: " + decoded.length);
        }

        long mostSigBits = 0;
        long leastSigBits = 0;
        for (int i = 0; i < 8; i++) mostSigBits = (mostSigBits << 8) | (decoded[i] & 0xff);
        for (int i = 8; i < 16; i++) leastSigBits = (leastSigBits << 8) | (decoded[i] & 0xff);
        return new UUID(mostSigBits, leastSigBits);
    }
}