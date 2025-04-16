package nilo.gridam.domain.analysis.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import nilo.gridam.domain.analysis.converter.AnalysisConverter;
import nilo.gridam.domain.analysis.dto.AnalysisRequestDto;
import nilo.gridam.domain.analysis.dto.AnalysisResponseDto;
import nilo.gridam.domain.analysis.entity.Analysis;
import nilo.gridam.domain.analysis.repository.AnalysisRepository;
import nilo.gridam.domain.diary.entity.Diary;
import nilo.gridam.domain.diary.repository.DiaryRepository;
import nilo.gridam.domain.image.entity.Image;
import nilo.gridam.domain.image.repository.ImageRepository;
import nilo.gridam.global.auth.config.FastApiConfig;
import nilo.gridam.global.exception.RestApiException;
import nilo.gridam.global.exception.code.status.GlobalErrorStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional
public class AnalysisServiceImpl implements AnalysisService {
    private final DiaryRepository diaryRepository;
    private final ImageRepository imageRepository;
    private final AnalysisRepository analysisRepository;
    private final DiarySendTemplate diarySendTemplate;
    private final FastApiConfig fastApiConfig;

    @Override
    public void createAnalysis(UUID diaryId) {
        //Diary 조회
        Diary diary = diaryRepository.findById(diaryId)
                .orElseThrow(() -> new RestApiException(GlobalErrorStatus.DIR_NOT_FOUND));
        //Image 조회
        Image image = imageRepository.findById(diary.getImage().getId())
                .orElseThrow(() -> new RestApiException(GlobalErrorStatus.FILE_NOT_FOUND));

        String fullUrl = fastApiConfig.getBaseUrl() + image.getUrl();

        System.out.println("diaryId: " + diaryId + "url: " + fullUrl + "content: " + diary.getContent());
        //분석 요청 생성
        AnalysisRequestDto.CreateAnalysis analysisRequest = AnalysisRequestDto.CreateAnalysis.builder()
                .diaryId(diaryId)
                .url(fullUrl)
                .content(diary.getContent())
                .build();
        AnalysisResponseDto.CreateAnalysis response = diarySendTemplate.sendGenerateAnalysisRequest(analysisRequest);
        /*
        Analysis analysis = Analysis.builder()
                .diary(diary)
                .analysis(response.getAnalysis())
                .build();

        if (analysisRepository.existsByDiary(diary))
            log.warn("이미 분석된 일기입니다. 저장을 생략합니다.");
        else
            analysisRepository.save(analysis);
         */
    }

    @Override
    public AnalysisResponseDto.CreateAnalysis saveAnalysisResult(AnalysisRequestDto.CreateAnalysis request) {
        Diary diary = diaryRepository.findById(request.getDiaryId())
                .orElseThrow(() -> new RestApiException(GlobalErrorStatus.DIR_NOT_FOUND));

        Analysis analysis = AnalysisConverter.toEntity(request);
        analysis.setDiary(diary);

        if (analysisRepository.existsByDiary(diary)) {
            log.warn("이미 분석된 일기입니다. 저장을 생략합니다.");
            return null;
        }
        return AnalysisConverter.toSaveDto(analysisRepository.save(analysis));
    }

    @Override
    public AnalysisResponseDto.GetAnalysis getAnalysis(UUID diaryId) {
        Diary diary = diaryRepository.findById(diaryId)
                .orElseThrow(() -> new RestApiException(GlobalErrorStatus.DIR_NOT_FOUND));

        Analysis analysis = analysisRepository.findByDiary(diary)
                .orElseThrow(() -> new RestApiException(GlobalErrorStatus.ANALYSIS_NOT_FOUND));

        return AnalysisConverter.toGetDto(analysis);
    }
}
