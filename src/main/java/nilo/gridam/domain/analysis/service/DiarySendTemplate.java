package nilo.gridam.domain.analysis.service;

import lombok.RequiredArgsConstructor;
import lombok.Value;
import nilo.gridam.domain.analysis.dto.AnalysisRequestDto;
import nilo.gridam.domain.analysis.dto.AnalysisResponseDto;
import nilo.gridam.global.auth.config.FastApiConfig;
import org.springframework.http.*;
import org.springframework.http.server.reactive.HttpHandler;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
@RequiredArgsConstructor
public class DiarySendTemplate {
    private final FastApiConfig fastApiConfig;

    public AnalysisResponseDto.CreateAnalysis sendGenerateAnalysisRequest(AnalysisRequestDto.CreateAnalysis analysisRequest) {
        String fastApiEndpoint = fastApiConfig.getEndpoint();

        RestTemplate restTemplate = new RestTemplate();

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<AnalysisRequestDto.CreateAnalysis> requestEntity = new HttpEntity<>(analysisRequest, headers);

        ResponseEntity<AnalysisResponseDto.CreateAnalysis> response = restTemplate.exchange(
                fastApiEndpoint,
                HttpMethod.POST,
                requestEntity,
                AnalysisResponseDto.CreateAnalysis.class
        );

        return response.getBody();
    }


}

