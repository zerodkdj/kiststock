# KISP Stock

한국투자증권 Open API를 활용한 주식 정보 조회 애플리케이션

## 프로젝트 개요

이 프로젝트는 한국투자증권의 Open API를 활용하여 실시간 주식 정보를 조회하고 관리하는 Spring Boot 기반의 RESTful API 서버입니다.
헥사고날 아키텍처 패턴을 적용하여 확장 가능하고 유지보수가 용이한 구조로 설계되었습니다.

## 기술 스택

- Java 17
- Spring Boot 3.5.9
- Spring Data JPA
- H2 Database
- Feign Client
- WebSocket

## 시작하기

### 1. 프로젝트 클론

```bash
git clone <repository-url>
cd kispstock
```

### 2. API 키 설정

한국투자증권 Open API 사용을 위해 API 키가 필요합니다.

1. [KIS Developers](https://apiportal.koreainvestment.com) 에서 회원가입 및 API 키 발급
2. `src/main/resources/application-local.yml.example` 파일을 복사하여 `application-local.yml` 생성:

```bash
cp src/main/resources/application-local.yml.example src/main/resources/application-local.yml
```

3. `application-local.yml` 파일에 발급받은 API 키 입력:

```yaml
api:
  kis:
    url: https://openapi.koreainvestment.com:9443
    appkey: your-kis-app-key-here
    appsecret: your-kis-app-secret-here
    authorization: Bearer your-authorization-token-here
```

> **⚠️ 주의**: `application-local.yml` 파일은 `.gitignore`에 포함되어 있어 Git에 커밋되지 않습니다. 절대로 API 키를 GitHub에 업로드하지 마세요!

### 3. 애플리케이션 실행

```bash
./gradlew bootRun
```

애플리케이션이 실행되면 `http://localhost:8080` 에서 API를 사용할 수 있습니다.

## API 엔드포인트

### 1. 종목 검색

전체 종목 조회:
```bash
GET /stocks/search
```

종목명으로 검색:
```bash
GET /stocks/search?name=삼성
```

### 2. 종목 상세정보 조회

```bash
GET /stocks/{stockCode}/info
```

예시:
```bash
GET /stocks/005930/info
```

### 3. 종목 가격 조회

```bash
GET /stocks/{stockCode}/price
```

### 4. 거래량 순위 조회

```bash
GET /stocks/volume-rankings
```

### 5. 등락률 순위 조회

```bash
GET /stocks/change-rate-rankings?sortType=0
```

- sortType: 0 (상승률), 1 (하락률)

## 개발 환경 설정

### IntelliJ IDEA

1. File → Open → 프로젝트 디렉토리 선택
2. Gradle 자동 import
3. Run → Edit Configurations → Spring Boot 설정
4. Active profiles: `local` 설정 (이미 application.yml에 기본 설정됨)

### VS Code

1. Java Extension Pack 설치
2. Spring Boot Extension Pack 설치
3. 프로젝트 열기

## 아키텍처

헥사고날 아키텍처(Ports and Adapters) 패턴 적용:

```
presentation (Controller)
    ↓
application (Service, UseCase)
    ↓
application (Port - Interface)
    ↓
infra (Adapter)
    ↓
infra (Repository, External API)
```

## 라이선스

MIT License
