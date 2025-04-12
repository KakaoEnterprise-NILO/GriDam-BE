package nilo.gridam.domain.Image.service;

import lombok.RequiredArgsConstructor;
import nilo.gridam.domain.Image.converter.ImageConverter;
import nilo.gridam.domain.Image.entity.Image;
import nilo.gridam.domain.Image.repository.ImageRepository;
import nilo.gridam.domain.enums.EntityType;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Service
@RequiredArgsConstructor
public class ImageService {

    private final ImageRepository imageRepository;
    private static final String UPLOAD_DIR = "/Users/9bonwook/workspace/GriDam/GriDam-BE/src/main/java/nilo/gridam/upload";

    // 이미지를 입력받으면 저장하는 함수
    // entityType과 entityId를 통해 어떤 엔티티에 속하는지 구분
    // entityType과 entityId는 해당 이미지를 사용하는 엔티티를 생성한 뒤에 설정
    @Transactional
    public Long saveImage(MultipartFile file, String explanation) throws IOException {
        // 파일 저장 경로 생성 (파일명은 원본 파일명을 사용)
        Path filePath = Paths.get(UPLOAD_DIR, file.getOriginalFilename());

        // 디렉토리 생성 (존재하지 않을 경우)
        Files.createDirectories(filePath.getParent());

        // 파일 저장
        file.transferTo(filePath.toFile());

        // Image 엔티티 생성 및 저장
        Image image = ImageConverter.toEntity(file, explanation);

        imageRepository.save(image);

        return image.getId();
    }
}
