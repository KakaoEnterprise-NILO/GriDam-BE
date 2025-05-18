package nilo.gridam.config;

import lombok.Getter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import software.amazon.awssdk.auth.credentials.AwsBasicCredentials;
import software.amazon.awssdk.auth.credentials.StaticCredentialsProvider;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.s3.S3Client;

import java.net.URI;

@Configuration
@Getter
public class KakaoStorageConfig {

    @Value("${cloud.kakao.object-storage.endpoint}")
    private String endpoint;

    @Value("${cloud.kakao.object-storage.credentials.access-key}")
    private String accessKey;

    @Value("${cloud.kakao.object-storage.credentials.secret-key}")
    private String secretAccessKey;

    @Value("${cloud.kakao.object-storage.region}")
    private String region;

    @Bean
    public S3Client kakaoS3Client() {
        return S3Client.builder()
                .credentialsProvider(StaticCredentialsProvider.create(
                        AwsBasicCredentials.create(accessKey, secretAccessKey)))
                .endpointOverride(URI.create(endpoint))
                .forcePathStyle(true)
                .region(Region.of(region))
                .build();
    }
}