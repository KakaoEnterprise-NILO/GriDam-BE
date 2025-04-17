package nilo.gridam.domain.image.service;

import com.amazonaws.services.s3.AmazonS3Client;
import com.amazonaws.services.s3.model.CannedAccessControlList;
import com.amazonaws.services.s3.model.ObjectMetadata;
import com.amazonaws.services.s3.model.PutObjectRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import nilo.gridam.config.AmazonConfig;
import nilo.gridam.domain.image.entity.Uuid;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Slf4j
@Component
@RequiredArgsConstructor
public class AmazonS3Manager {

    private final AmazonS3Client amazonS3Client;
    private final AmazonConfig amazonConfig;


    public String upload(MultipartFile file, String dirName, Uuid uuid) throws IOException {
        String fileName = dirName + "/" + uuid.getUuid() + getFileExtension(file.getOriginalFilename());

        ObjectMetadata metadata = new ObjectMetadata();
        metadata.setContentLength(file.getSize());
        metadata.setContentType(file.getContentType());  // 중요! content-type 설정해야 이미지로 인식됨

        // 업로드
        amazonS3Client.putObject(
                new PutObjectRequest(amazonConfig.getBucket(), fileName, file.getInputStream(), metadata)
                        //.withCannedAcl(CannedAccessControlList.PublicRead) // public 권한
        );

        return amazonS3Client.getUrl(amazonConfig.getBucket(), fileName).toString();
    }

    private String getFileExtension(String fileName) {
        if (fileName == null || !fileName.contains(".")) return "";
        return fileName.substring(fileName.lastIndexOf("."));
    }
}