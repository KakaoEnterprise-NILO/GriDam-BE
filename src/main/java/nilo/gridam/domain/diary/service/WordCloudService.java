package nilo.gridam.domain.diary.service;

import nilo.gridam.domain.diary.dto.WordCloudResponseDTO;

import java.util.UUID;

public interface WordCloudService {
    void generateWordCloudForAllUser();

    WordCloudResponseDTO generateWordCloud(UUID userId);
    
    WordCloudResponseDTO getWordCloud(UUID userId);
} 