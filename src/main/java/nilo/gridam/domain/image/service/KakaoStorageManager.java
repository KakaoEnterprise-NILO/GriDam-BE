package nilo.gridam.domain.image.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import nilo.gridam.domain.image.entity.Uuid;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.DeleteObjectRequest;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

@Slf4j
@Component
@RequiredArgsConstructor
public class KakaoStorageManager {

    private final S3Client kakaoS3Client;

    @Value("${cloud.kakao.object-storage.endpoint}")
    private String endpoint;

    @Value("${cloud.kakao.object-storage.bucket}")
    private String bucketName;

    @Value("${cloud.kakao.object-storage.project-id}")
    private String projectId;

    public String upload(MultipartFile file, String dirName, Uuid uuid) throws IOException {
        String fileName = dirName + "/" + uuid + getFileExtension(file.getOriginalFilename());

        // MultipartFile → TempFile 변환
        Path tempFile = Files.createTempFile(null, null);
        Files.copy(file.getInputStream(), tempFile, java.nio.file.StandardCopyOption.REPLACE_EXISTING);

        PutObjectRequest putObjectRequest = PutObjectRequest.builder()
                .bucket(bucketName)
                .key(fileName)
                .contentType(file.getContentType())
                .build();

        kakaoS3Client.putObject(putObjectRequest, tempFile);

        Files.delete(tempFile);

        // 카카오 오브젝트 스토리지 URL 반환
        return endpoint + "/v1/" + projectId + "/" + bucketName + "/" + fileName;
    }

    // fileName : 삭제할 파일명
    public void deleteObject(String bucketName, String fileName){
        try {
            DeleteObjectRequest deleteObjectRequest = DeleteObjectRequest.builder()
                    .bucket(bucketName)
                    .key(fileName)
                    .build();

            kakaoS3Client.deleteObject(deleteObjectRequest);

        } catch (Exception e){
            log.error("이미지 삭제 오류 발생: {}", e.getMessage());
        }
    }

    private String getFileExtension(String fileName) {
        if (fileName == null || !fileName.contains(".")) return "";
        return fileName.substring(fileName.lastIndexOf("."));
    }
}