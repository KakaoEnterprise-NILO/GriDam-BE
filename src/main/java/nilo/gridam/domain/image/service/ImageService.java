package nilo.gridam.domain.image.service;

import lombok.RequiredArgsConstructor;
import nilo.gridam.domain.enums.EntityType;
import nilo.gridam.domain.image.converter.ImageConverter;
import nilo.gridam.domain.image.dto.ImageRequestDto;
import nilo.gridam.domain.image.dto.ImageResponseDto;
import nilo.gridam.domain.image.entity.Image;
import nilo.gridam.domain.image.repository.ImageRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ImageService {

    private final ImageRepository imageRepository;
    private static final String UPLOAD_DIR = "/Users/myeongseo/Intellj/GriDam-BE/src/main/java/nilo/gridam/upload";

    // 이미지를 입력받으면 저장하는 함수
    // entityType과 entityId를 통해 어떤 엔티티에 속하는지 구분
    // entityType과 entityId는 해당 이미지를 사용하는 엔티티를 생성한 뒤에 설정
    @Transactional
    public Image saveImage(ImageRequestDto.ImageUpload request, MultipartFile file) throws IOException {
        // 원본 확장자 추출
        String originalFilename = file.getOriginalFilename();
        String extension = originalFilename.substring(originalFilename.lastIndexOf('.'));

        // 고유한 파일명 생성
        String uniqueFilename = UUID.randomUUID() + extension;

        // 실제 저장 경로 생성
        Path filePath = Paths.get(UPLOAD_DIR, uniqueFilename);
        Files.createDirectories(filePath.getParent());

        // 파일 저장
        file.transferTo(filePath.toFile());

        // URL 경로: 실제 접근 가능한 URL로 구성 (예: "/upload/파일명")
        String imageUrl = "/upload/" + uniqueFilename;

        // Image 엔티티 생성 및 저장
        Image image = ImageConverter.toEntity(request);
        image.setUrl(imageUrl);

        return imageRepository.save(image);
    }
}
