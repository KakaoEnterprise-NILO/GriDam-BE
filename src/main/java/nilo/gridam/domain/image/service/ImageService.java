package nilo.gridam.domain.image.service;

import lombok.RequiredArgsConstructor;
import nilo.gridam.config.KakaoStorageConfig;
import nilo.gridam.domain.enums.ImageSource;
import nilo.gridam.domain.image.converter.ImageConverter;
import nilo.gridam.domain.image.dto.ImageRequestDto;
import nilo.gridam.domain.image.entity.ImageFile;
import nilo.gridam.domain.image.entity.Uuid;
import nilo.gridam.domain.image.repository.ImageFileRepository;
import nilo.gridam.domain.image.repository.UuidRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ImageService {

    private final ImageFileRepository imageFileRepository;
    private final UuidRepository uuidRepository;
    private final KakaoStorageManager kakaoStorageManager;

    @Value("${cloud.kakao.object-storage.path.diary}")
    private String diaryPath;

    @Value("${cloud.kakao.object-storage.path.user}")
    private String userProfilePath;

    // 이미지를 입력받으면 저장하는 함수
    // entityType과 entityId를 통해 어떤 엔티티에 속하는지 구분
    // entityType과 entityId는 해당 이미지를 사용하는 엔티티를 생성한 뒤에 설정
    @Transactional
    public ImageFile uploadImage(MultipartFile file) throws IOException {

        // 원본 확장자 추출
        String originalFilename = file.getOriginalFilename();
        String extension = originalFilename.substring(originalFilename.lastIndexOf('.'));

        // 고유한 파일명 생성
        String uuid = UUID.randomUUID().toString();
        Uuid savedUuid = uuidRepository.save(Uuid.builder().uuid(uuid).build());

        // 이미지 파일 업로드 및 URL 반환
        String imageUrl = kakaoStorageManager.upload(file, diaryPath, savedUuid);

        // Image 엔티티 생성 및 저장
        ImageFile imageFile = ImageConverter.toImage(imageUrl);
        imageFile.setUrl(imageUrl);

        return imageFileRepository.save(imageFile);
    }

    public ImageFile saveCrawlingImage(ImageRequestDto.SaveImage request) {
        // 중복 검사
        Optional<ImageFile> existing = imageFileRepository
                .findByApiImageIdAndImageSource(request.getApiImageId(), ImageSource.of(request.getImageSource()));

        ImageFile imageFile = existing.orElseGet(() -> ImageConverter.toSaveImage(request));
        // 이미 저장된 경우 기존 객체 반환
        return imageFileRepository.save(imageFile);
    }

    @Transactional
    public String uploadUserProfileImage(MultipartFile file) throws IOException {
        // 원본 확장자 추출
        String originalFilename = file.getOriginalFilename();
        String extension = originalFilename.substring(originalFilename.lastIndexOf('.'));

        // 고유한 파일명 생성
        String uuid = UUID.randomUUID().toString();
        Uuid savedUuid = uuidRepository.save(Uuid.builder().uuid(uuid).build());

        // 이미지 파일 업로드 및 URL 반환
        return kakaoStorageManager.upload(file, userProfilePath, savedUuid);
    }
}
