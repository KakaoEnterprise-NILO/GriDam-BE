# GriDam Backend

📝 **GriDam**은 감정을 기록하고 공유하는 소셜 다이어리 플랫폼입니다.

![image](https://github.com/user-attachments/assets/9443be31-ec68-46f9-95b5-f178489dc556)

## 🧑‍💻 기술 스택 👩‍💻

### Backend
- Java 17
- Spring Boot 3.4.4
- Spring Security
- Spring Data JPA
- Spring Data Redis
- Spring Data MongoDB
- Spring Kafka
- QueryDSL
- MySQL
- Redis
- MongoDB
- Kafka
- JWT
- Swagger
- Docker

### 인프라
- GitHub Actions (CI/CD)
- Docker Hub
- Kakao Object Storage

## 🚀 주요 기능

- 소셜 로그인 (Kakao, Naver)
- SMS 인증
- 감정 분석 및 기록
- 다이어리 작성 및 공유
- 피드 시스템
- 팔로우/팔로잉
- 이미지 업로드

## 🏠 프로젝트 구조

```
src/main/java/nilo/gridam/
├── config/                 # 설정 파일
├── domain/                 # 도메인 모델
│   ├── community/         # 커뮤니티 관련 기능
│   ├── diary/            # 다이어리 관련 기능
│   └── user/             # 사용자 관련 기능
├── global/                # 전역 설정
│   ├── auth/             # 인증 관련
│   ├── common/           # 공통 기능
│   └── exception/        # 예외 처리
└── GridamApplication.java # 메인 애플리케이션
```

## ➡️ 시작하기

### 필수 요구사항
- JDK 17
- Docker
- MySQL
- Redis
- MongoDB
- Kafka

### 환경 설정
1. `application-secret.yml` 파일을 생성하고 필요한 설정을 추가합니다.
```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/gridam
    username: your_username
    password: your_password
  data:
    redis:
      host: localhost
      port: 6379
      password: your_redis_password
    mongodb:
      uri: mongodb://localhost:27017/gridam
      database: gridam
  jwt:
    secret: your_jwt_secret
  sms:
    SMS_API_KEY: your_sms_api_key
    SMS_API_SECRET: your_sms_api_secret
    SMS_SENDER: your_sms_sender
  security:
    oauth2:
      client:
        registration:
          naver:
            client-id: your_naver_client_id
            client-secret: your_naver_client_secret
          kakao:
            client-id: your_kakao_client_id
```

### 빌드 및 실행
```bash
# 프로젝트 빌드
./gradlew clean build

# 애플리케이션 실행
./gradlew bootRun
```

### Docker로 실행
```bash
# Docker 이미지 빌드
docker build -t gridam-backend .

# Docker 컨테이너 실행
docker run -p 8080:8080 gridam-backend
```

## 📄 API 문서
Swagger UI를 통해 API 문서를 확인할 수 있습니다.
- URL: `http://158.180.93.50/swagger-ui/index.html`

## 🛠️ CI/CD
GitHub Actions를 통해 자동화된 빌드 및 배포 파이프라인이 구성되어 있습니다.
- develop 브랜치에 push 시 자동으로 빌드 및 Docker 이미지 배포
- Docker Hub에 이미지 자동 업로드

