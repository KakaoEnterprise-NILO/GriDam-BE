# 🌌 Gridam Backend

> 하루의 기억을 감정으로 기록하고, 시각화하여 공유하는 감성 아카이브 플랫폼

<p align="center">
  <img width="60%" src="https://github.com/user-attachments/assets/e0397c12-319b-467d-8ddc-1ab11ec67896" />
</p>
<br/>

## ✨ 서비스 소개

Gridam은 사용자의 일기를 기반으로 감정을 분석하고,  
이를 카드·이미지·통계 형태로 시각화하는 플랫폼입니다.

**기록 → 감정 분석 → 콘텐츠 생성 → 공유**

## 🔥 주요 기능

- 🔐 소셜 로그인 (Kakao, Naver)
- 📱 SMS 인증
- 📝 일기 작성 및 감정 분석  
- 🎨 감정 카드 및 이미지 생성  
- 🌐 피드 공유
- 🤝 팔로우 / 팔로잉
- 📊 감정 통계 및 캘린더  
- 🔔 알림

<br/>

## 🎯 Backend 역할

- 사용자 인증 및 권한 관리 (JWT 기반)
- 일기 데이터 저장 및 감정 분석 요청 처리
- AI 서버(FastAPI)와의 통신 및 결과 가공
- Kafka 기반 이벤트 처리 (알림, 피드 등)
- Redis 캐싱을 통한 성능 최적화
<br/>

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

## 🏗️ 아키텍처

<p align="center">
  <img width="65%" src="https://github.com/user-attachments/assets/d8447f7f-ce5e-4f68-ba20-f8119212d62d" />
</p>
<br/>

## 🛠 기술 스택

### ⚙️ Backend
<p>
  <img src="https://img.shields.io/badge/Java-17-007396?style=flat&logo=java&logoColor=white"/>
  <img src="https://img.shields.io/badge/Spring Boot-3.4.4-6DB33F?style=flat&logo=spring-boot&logoColor=white"/>
  <img src="https://img.shields.io/badge/Spring Security-6DB33F?style=flat&logo=spring-security&logoColor=white"/>
  <img src="https://img.shields.io/badge/JPA-59666C?style=flat"/>
  <img src="https://img.shields.io/badge/QueryDSL-0288D1?style=flat"/>
  <img src="https://img.shields.io/badge/Kafka-231F20?style=flat&logo=apachekafka&logoColor=white"/>
  <img src="https://img.shields.io/badge/Redis-DC382D?style=flat&logo=redis&logoColor=white"/>
  <img src="https://img.shields.io/badge/MongoDB-47A248?style=flat&logo=mongodb&logoColor=white"/>
  <img src="https://img.shields.io/badge/MySQL-4479A1?style=flat&logo=mysql&logoColor=white"/>
  <img src="https://img.shields.io/badge/JWT-000000?style=flat"/>
  <img src="https://img.shields.io/badge/Swagger-85EA2D?style=flat&logo=swagger&logoColor=black"/>
</p>

### ⚙️ Infra
<p>
  <img src="https://img.shields.io/badge/Docker-2496ED?style=flat&logo=docker&logoColor=white" />
  <img src="https://img.shields.io/badge/Kakao Object Storage-FFCD00?style=flat&logo=kakao&logoColor=black" />
  <img src="https://img.shields.io/badge/GitHub Actions-2088FF?style=flat&logo=githubactions&logoColor=white" />
  <img src="https://img.shields.io/badge/Kubernetes-326CE5?style=flat&logo=kubernetes&logoColor=white" />
</p>

### 📌 정리

- **Framework**: Spring Boot, Spring Security  
- **Data**: JPA, Redis, MongoDB, MySQL  
- **Messaging**: Kafka  
- **Query**: QueryDSL  
- **Auth**: JWT  
- **Docs**: Swagger  
- **Infra**: Docker 기반 컨테이너 환경
  
<br/>

## ➡️ 시작하기

### 🧰 필수 요구사항

<p>
  <img src="https://img.shields.io/badge/JDK-17-007396?style=flat&logo=java&logoColor=white"/>
  <img src="https://img.shields.io/badge/Docker-2496ED?style=flat&logo=docker&logoColor=white"/>
  <img src="https://img.shields.io/badge/MySQL-4479A1?style=flat&logo=mysql&logoColor=white"/>
  <img src="https://img.shields.io/badge/Redis-DC382D?style=flat&logo=redis&logoColor=white"/>
  <img src="https://img.shields.io/badge/MongoDB-47A248?style=flat&logo=mongodb&logoColor=white"/>
  <img src="https://img.shields.io/badge/Kafka-231F20?style=flat&logo=apachekafka&logoColor=white"/>
</p>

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
<br/>

## 👥 Team

### 👨‍💻 Backend
| <img width="120px" src="https://avatars.githubusercontent.com/G9bonwook" /> | <img width="120px" src="https://avatars.githubusercontent.com/ohu-star" /> | <img width="120px" src="https://avatars.githubusercontent.com/spenshark" /> |<img width="120px" src="https://avatars.githubusercontent.com/Sharon0320" /> | <img width="120px" src="https://avatars.githubusercontent.com/jihoonkim501" /> |
|:---:|:---:|:---:|:---:|:---:|
| PL/BE | BE | BE | Infra | Infra |
| [구본욱](https://github.com/G9bonwook) | [정명서](https://github.com/ohu-star) | [이상준](https://github.com/spenshark) | [이재용](https://github.com/Sharon0320) | [김지훈](https://github.com/jihoonkim501) |

## 개발 기간
#### 개발 기간: 2025. 04 ~ 2025. 06

