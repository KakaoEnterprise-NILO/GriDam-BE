package nilo.gridam.domain.user.service;

import nilo.gridam.domain.user.dto.WordCloudResponseDTO;

import java.util.UUID;

public interface WordCloudService {
    void generateWordCloudForAllUser();

    WordCloudResponseDTO generateWordCloud(UUID userId);
    
    WordCloudResponseDTO getWordCloud(UUID userId);
} 