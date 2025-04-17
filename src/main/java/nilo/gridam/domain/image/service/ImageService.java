package nilo.gridam.domain.image.service;

import lombok.RequiredArgsConstructor;
import nilo.gridam.config.AmazonConfig;
import nilo.gridam.domain.enums.EntityType;
import nilo.gridam.domain.image.converter.ImageConverter;
import nilo.gridam.domain.image.dto.ImageRequestDto;
import nilo.gridam.domain.image.dto.ImageResponseDto;
import nilo.gridam.domain.image.entity.Image;
import nilo.gridam.domain.image.entity.Uuid;
import nilo.gridam.domain.image.repository.ImageRepository;
import nilo.gridam.domain.image.repository.UuidRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ImageService {

    private final ImageRepository imageRepository;
    private final UuidRepository uuidRepository;
    private final AmazonS3Manager s3Manager;
    private final AmazonConfig amazonConfig;

    // 이미지를 입력받으면 저장하는 함수
    // entityType과 entityId를 통해 어떤 엔티티에 속하는지 구분
    // entityType과 entityId는 해당 이미지를 사용하는 엔티티를 생성한 뒤에 설정
    @Transactional
    public Image saveImage(ImageRequestDto.ImageUpload request, MultipartFile file) throws IOException {

        // 원본 확장자 추출
        String originalFilename = file.getOriginalFilename();
        String extension = originalFilename.substring(originalFilename.lastIndexOf('.'));

        // 고유한 파일명 생성
        String uuid = UUID.randomUUID().toString();
        Uuid savedUuid = uuidRepository.save(Uuid.builder().uuid(uuid).build());

        // 이미지 파일 업로드 및 URL 반환
        String imageUrl = s3Manager.upload(file, amazonConfig.getImagePath(), savedUuid);

        // Image 엔티티 생성 및 저장
        Image image = ImageConverter.toEntity(request);
        image.setUrl(imageUrl);

        return imageRepository.save(image);
    }
}
