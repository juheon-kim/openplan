# 보험 상품 관리 시스템 (OpenAcademy)

## 📋 과제 개요

B2B 보험 플랫폼의 보험 설계(견적) 시스템 백엔드 API를 개발해 주세요. 보험 상품 선택부터 설계 생성, 보험료 계산까지의 전 과정을 구현하는 것이 목표입니다.

## 🎯 개발 요구사항

### 필수 기술 스택
- **Spring Boot 3.4 이상**
- **Java(17 또는 21), Kotlin**
- **Gradle**
- **Spring Data JPA (Hibernate)**
- **H2 Database**

### 필수 구현 사항
- ✅ **비동기 처리 적용** (Spring @Async 또는 Queue-Message Queue도 가능)
- ✅ **ORM을 이용한 데이터 모델링**
- ✅ **RESTful API 설계**
- ✅ **에러 처리 전략 구현**

## 📋 프로젝트 개요

보험 상품과 담보를 효율적으로 관리하기 위한 Spring Boot 기반의 RESTful API 시스템입니다. 
H2 인메모리 데이터베이스를 사용하여 빠른 개발과 테스트가 가능하며, 
SpringDoc OpenAPI를 통한 자동 API 문서화를 지원합니다.

## 🏗️ 프로젝트 구조

```
openacademy/
├── app/                          # 메인 애플리케이션 모듈
│   ├── src/main/java/com/openplan/app/
│   │   ├── config/              # 설정 클래스
│   │   ├── controller/          # REST 컨트롤러
│   │   ├── service/             # 비즈니스 로직
│   │   └── vo/                  # Value Objects
│   └── src/main/resources/
│       └── application.yml      # 애플리케이션 설정
├── common/                       # 공통 모듈
│   ├── src/main/java/com/openplan/common/
│   │   ├── entity/              # JPA 엔티티
│   │   ├── repository/          # JPA 리포지토리
│   │   ├── dto/                 # Data Transfer Objects
│   │   └── mapper/              # MapStruct 매퍼
│   └── src/main/resources/
│       └── application-common-dev.yml  # 공통 설정
├── build.gradle                 # Gradle 빌드 설정
├── settings.gradle              # Gradle 프로젝트 설정
└── README.md                    # 프로젝트 문서
```

## 🚀 프로젝트 빌드 및 실행 방법

### 1. 사전 요구사항

- **Java**: 17 이상
- **Gradle**: 8.0 이상 (Gradle Wrapper 포함)
- **IDE**: IntelliJ IDEA, Eclipse, VS Code 등

### 2. 프로젝트 클론 및 빌드

```bash
# 프로젝트 클론
git clone <repository-url>
cd openacademy

# 프로젝트 빌드
./gradlew clean build

# 또는 Windows의 경우
gradlew.bat clean build
```

### 3. 애플리케이션 실행

#### 방법 1: Gradle을 통한 실행
```bash
# 개발 프로파일로 실행
./gradlew :app:bootRun --args='--spring.profiles.active=dev'

# 또는 Windows의 경우
gradlew.bat :app:bootRun --args="--spring.profiles.active=dev"
```

#### 방법 2: JAR 파일 실행
```bash
# JAR 파일 빌드
./gradlew :app:bootJar

# JAR 파일 실행
java -jar app/build/libs/app-0.0.1-SNAPSHOT.jar --spring.profiles.active=dev
```

#### 방법 3: IDE에서 실행
1. IntelliJ IDEA에서 `AppApplication.java` 파일 열기
2. `main` 메서드 옆의 실행 버튼 클릭
3. Run Configuration에서 VM Options에 `-Dspring.profiles.active=dev` 추가

### 4. 서버 상태 확인

```bash
# Health Check
curl http://localhost:8080/actuator/health

# 응답 예시
{"status":"UP"}
```

## 📚 API 사용 가이드

### 기본 정보

- **Base URL**: `http://localhost:8080`
- **API 버전**: v1
- **Content-Type**: `application/json`

### 주요 API 엔드포인트

#### 1. 상품 관리 API

##### 상품 목록 조회
```http
GET /api/v1/products
```

**응답 예시:**
```json
{
  "code": "200",
  "message": "상품 목록 조회 성공",
  "data": [
    {
      "productId": "2024101101001",
      "productCode": "1001",
      "productName": "자동차종합보험"
    },
    {
      "productId": "2024101101002",
      "productCode": "1002",
      "productName": "주택화재보험"
    }
  ]
}
```

##### 상품 상세 조회
```http
GET /api/v1/products/{productId}
```

**응답 예시:**
```json
{
  "code": "200",
  "message": "상품 상세 조회 성공",
  "data": {
    "productId": "2024101101001",
    "productCode": "1001",
    "productName": "자동차종합보험",
    "basePremium": 500000.00,
    "description": "자동차 관련 종합 보험 상품",
    "isActive": "Y",
    "availableCoverages": [
      {
        "coverageId": "2024101102001",
        "coverageCode": "2001",
        "coverageName": "대인배상Ⅰ",
        "additionalPremium": 0.00,
        "description": "대인배상보험 1종",
        "isAvailable": "Y"
      }
    ]
  }
}
```

#### 2. 설계 관리 API (비동기 처리)

##### 보험 설계 생성 (비동기)
```http
POST /api/v1/designs
Content-Type: application/json

{
  "customerId": "2024101103001",
  "productId": "2024101101001",
  "designName": "김철수 자동차보험 설계",
  "coverageIds": ["2024101102001", "2024101102002"],
  "createdBy": "admin"
}
```

**응답 예시:**
```json
{
  "code": "200",
  "message": "보험 설계 생성 요청이 접수되었습니다",
  "data": {
    "designId": "2024101104001",
    "status": "PENDING",
    "message": "설계 생성이 진행 중입니다. 상태 조회 API를 통해 진행 상황을 확인하세요."
  }
}
```

##### 설계 상태 조회 (비동기 처리 모니터링)
```http
GET /api/v1/designs/{designId}/status
```

**응답 예시:**
```json
{
  "code": "200",
  "message": "설계 상태 조회 성공",
  "data": {
    "designId": "2024101104001",
    "designStatus": "PROCESSING",
    "progress": 75,
    "errorMessage": null,
    "processingStartAt": "2025-10-11T11:51:41.753778Z",
    "processingEndAt": null,
    "estimatedCompletionAt": "2025-10-11T11:52:00.000000Z"
  }
}
```

##### 설계 상세 조회
```http
GET /api/v1/designs/{designId}
```

**응답 예시:**
```json
{
  "code": "200",
  "message": "설계 상세 조회 성공",
  "data": {
    "designId": "2024101104001",
    "customerId": "2024101103001",
    "customerName": "김철수",
    "productId": "2024101101001",
    "productName": "자동차종합보험",
    "designName": "김철수 자동차보험 설계",
    "basePremium": 500000.00,
    "totalPremium": 750000.00,
    "designStatus": "COMPLETED",
    "errorMessage": null,
    "processingStartAt": "2025-10-11T11:51:41.753778Z",
    "processingEndAt": "2025-10-11T11:51:45.123456Z",
    "createdAt": "2025-10-11T11:51:41.753778Z",
    "updatedAt": "2025-10-11T11:51:45.123456Z",
    "coverages": [
      {
        "coverageId": "2024101102001",
        "coverageCode": "2001",
        "coverageName": "대인배상Ⅰ",
        "coverageType": "MANDATORY",
        "premium": 0.00,
        "isSelected": true,
        "description": "대인배상보험 1종"
      }
    ]
  }
}
```

##### 담보 변경
```http
PUT /api/v1/designs/{designId}/coverages
Content-Type: application/json

{
  "coverageIds": ["2024101102001", "2024101102004"],
  "updatedBy": "admin"
}
```

### 비동기 처리 흐름

#### 1. 설계 생성 요청
1. 클라이언트가 `POST /api/v1/designs`로 설계 생성 요청
2. 서버가 즉시 `PENDING` 상태로 설계 ID 반환
3. `@Async` 어노테이션으로 백그라운드에서 보험료 계산 시작

#### 2. 상태 모니터링
1. 클라이언트가 `GET /api/v1/designs/{designId}/status`로 진행 상황 확인
2. 상태: `PENDING` → `PROCESSING` → `COMPLETED` 또는 `FAILED`
3. 진행률과 예상 완료 시간 제공

#### 3. 결과 조회
1. `GET /api/v1/designs/{designId}`로 완성된 설계 상세 정보 조회
2. 계산된 보험료, 선택된 담보 정보 등 포함

### API 문서화

SpringDoc OpenAPI를 통한 자동 생성된 API 문서를 확인할 수 있습니다:

- **Swagger UI**: `http://localhost:8080/swagger-ui.html`
- **OpenAPI JSON**: `http://localhost:8080/api-docs`

## 🗄️ 데이터베이스 설정 방법

### H2 인메모리 데이터베이스

이 프로젝트는 개발 및 테스트를 위해 H2 인메모리 데이터베이스를 사용합니다.

#### 설정 파일 위치
- **공통 설정**: `common/src/main/resources/application-common-dev.yml`
- **애플리케이션 설정**: `app/src/main/resources/application.yml`

#### H2 콘솔 접속

1. **URL**: `http://localhost:8080/h2-console/`
2. **접속 정보**:
   - **JDBC URL**: `jdbc:h2:mem:openplan;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE`
   - **User Name**: `sa`
   - **Password**: (비워두기)

#### 데이터베이스 특징

- **모드**: 인메모리 (In-Memory)
- **데이터 지속성**: 서버 재시작 시 초기화
- **초기 데이터**: DataLoader에 의해 자동 로딩
- **테이블 자동 생성**: Hibernate DDL Auto Update

#### 주요 테이블

| 테이블명 | 설명 |
|---------|------|
| `TB_PRODUCT` | 보험 상품 정보 |
| `TB_COVERAGE` | 담보 정보 |
| `TB_CUSTOMER` | 고객 정보 |
| `TB_COMMON` | 공통 코드 |
| `TB_DESIGN` | 설계 정보 |
| `TB_DESIGN_COVERAGE` | 설계별 담보 정보 |

### 프로덕션 환경 설정

프로덕션 환경에서는 다음과 같이 설정을 변경할 수 있습니다:

```yaml
# application-prod.yml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/openacademy
    username: ${DB_USERNAME}
    password: ${DB_PASSWORD}
    driver-class-name: org.postgresql.Driver
  jpa:
    hibernate:
      ddl-auto: validate
```

## 🛠️ 주요 기술 선택 이유

### 1. Spring Boot 3.4.10

**선택 이유:**
- **과제 요구사항 충족**: Spring Boot 3.4 이상 요구사항 만족
- **빠른 개발**: 자동 설정과 스타터 의존성으로 빠른 프로토타이핑
- **마이크로서비스 지원**: 내장 서버와 Actuator로 모니터링 용이
- **생태계**: 풍부한 Spring 생태계와 커뮤니티 지원

### 2. H2 인메모리 데이터베이스

**선택 이유:**
- **과제 요구사항 충족**: H2 Database 요구사항 만족
- **개발 효율성**: 별도 DB 서버 설치 없이 즉시 개발 가능
- **테스트 용이성**: 격리된 환경에서 안전한 테스트
- **빠른 성능**: 메모리 기반으로 빠른 쿼리 실행
- **콘솔 지원**: 웹 기반 DB 관리 도구 제공

### 3. Spring Data JPA

**선택 이유:**
- **과제 요구사항 충족**: Spring Data JPA (Hibernate) 요구사항 만족
- **ORM 데이터 모델링**: 과제 요구사항인 ORM을 이용한 데이터 모델링 구현
- **생산성**: 반복적인 CRUD 코드 자동 생성
- **타입 안전성**: 컴파일 타임에 쿼리 오류 검출
- **표준화**: JPA 표준을 통한 데이터베이스 독립성
- **캐싱**: 1차, 2차 캐시 지원

### 4. Spring @Async (비동기 처리)

**선택 이유:**
- **과제 요구사항 충족**: 비동기 처리 적용 요구사항 만족
- **보험 설계 처리**: 보험료 계산 등 시간이 소요되는 작업을 비동기로 처리
- **사용자 경험**: 설계 생성 요청 후 즉시 응답, 상태 조회로 진행 상황 확인
- **확장성**: ThreadPoolTaskExecutor를 통한 스레드 풀 관리

### 5. RESTful API 설계

**선택 이유:**
- **과제 요구사항 충족**: RESTful API 설계 요구사항 만족
- **표준화**: HTTP 메서드와 상태 코드를 활용한 표준적인 API 설계
- **확장성**: RESTful 원칙을 통한 API 확장성 보장
- **문서화**: SpringDoc OpenAPI를 통한 자동 API 문서 생성

### 6. MapStruct

**선택 이유:**
- **성능**: 컴파일 타임 코드 생성으로 런타임 오버헤드 없음
- **타입 안전성**: 컴파일 타임에 매핑 오류 검출
- **가독성**: 명시적인 매핑 규칙으로 코드 이해 용이
- **Lombok 호환**: Lombok과 함께 사용 가능

### 7. SpringDoc OpenAPI

**선택 이유:**
- **자동 문서화**: 어노테이션 기반 API 문서 자동 생성
- **실시간 테스트**: Swagger UI를 통한 API 테스트
- **표준 준수**: OpenAPI 3.0 표준 준수
- **유지보수성**: 코드 변경 시 문서 자동 업데이트

### 8. Gradle 멀티 모듈

**선택 이유:**
- **모듈화**: 관심사 분리로 코드 구조 개선
- **재사용성**: 공통 모듈의 다른 프로젝트 재사용 가능
- **빌드 최적화**: 변경된 모듈만 빌드하여 성능 향상
- **의존성 관리**: 모듈 간 명확한 의존성 관리

### 9. 예외 처리 전략

**선택 이유:**
- **과제 요구사항 충족**: 에러 처리 전략 구현 요구사항 만족
- **일관된 응답**: ResData 래퍼를 통한 일관된 API 응답 형식
- **상세한 에러 정보**: 에러 코드, 메시지, 상세 정보 제공
- **사용자 친화적**: 클라이언트가 이해하기 쉬운 에러 메시지

#### 예외 처리 원칙

1. **로깅 우선**: 모든 예외는 적절한 로그 레벨로 기록
2. **커스텀 예외**: 비즈니스 로직에 맞는 명확한 예외 클래스 사용
3. **전역 처리**: `@ControllerAdvice`와 `@ExceptionHandler`로 중앙화된 예외 처리
4. **적절한 로그 레벨**: ERROR, WARN, INFO 레벨 구분하여 문제 추적 가능
5. **높은 계층 처리**: 불필요한 try-catch 최소화, 컨트롤러 레벨에서 처리
6. **HTTP 상태 코드**: 적절한 상태 코드로 클라이언트 응답 이해도 향상
7. **보안 고려**: 민감한 정보(비밀번호, API 키)는 예외 메시지에 포함하지 않음

#### 예외 처리 구조

```
예외 발생 → 로깅 → 커스텀 예외 변환 → @ControllerAdvice → 적절한 HTTP 응답
```

#### 주요 예외 클래스

- **BusinessException**: 비즈니스 로직 예외
- **ValidationException**: 입력 데이터 검증 예외  
- **ResourceNotFoundException**: 리소스 조회 실패 예외
- **SystemException**: 시스템 레벨 예외

### 10. API 명세서 (SpringDoc OpenAPI)

**선택 이유:**
- **과제 요구사항 충족**: API 명세서 작성 요구사항 만족
- **자동 문서화**: 코드 변경 시 자동으로 API 문서 업데이트
- **개발자 친화적**: Swagger UI를 통한 직관적인 API 테스트 환경
- **표준 준수**: OpenAPI 3.0 표준을 따르는 명세서

#### API 문서 접근 방법

1. **Swagger UI**: `http://localhost:8080/swagger-ui.html`
2. **OpenAPI JSON**: `http://localhost:8080/api-docs`

#### 주요 API 엔드포인트

##### 상품 관리 API
- `GET /api/v1/products` - 상품 목록 조회
- `GET /api/v1/products/{productId}` - 상품 상세 조회

##### 설계 관리 API
- `POST /api/v1/designs` - 보험 설계 생성 (비동기)
- `GET /api/v1/designs/{designId}/status` - 설계 상태 조회
- `GET /api/v1/designs/{designId}` - 설계 상세 조회
- `PUT /api/v1/designs/{designId}/coverages` - 담보 변경

#### API 문서 특징

- **상세한 설명**: 각 API의 목적, 사용법, 응답 데이터 설명
- **예시 제공**: 요청/응답 예시 및 사용 시나리오
- **에러 코드**: 가능한 에러 상황과 대응 방법
- **비동기 처리**: 설계 생성의 비동기 처리 흐름 설명
- **상태 관리**: 설계 상태별 의미와 처리 방법

### 11. Try-Catch 전략 (최악의 상황 대비)

**선택 이유:**
- **최악의 상황 대비**: 예상치 못한 시스템 레벨 오류에 대한 방어 코드
- **안정성 향상**: 애플리케이션의 전반적인 안정성과 신뢰성 확보
- **사용자 경험**: 클라이언트에게 일관된 오류 응답 제공
- **운영 편의성**: 상세한 로깅을 통한 문제 추적 및 해결 용이성

#### Try-Catch 적용 원칙

1. **컨트롤러 레벨**: 클라이언트 요청 처리 중 예상치 못한 오류
2. **서비스 레벨**: 비즈니스 로직 처리 중 시스템 레벨 오류
3. **비동기 메서드**: 백그라운드 처리 중 오류 방지
4. **데이터베이스 작업**: 트랜잭션 관련 오류 처리
5. **외부 API 호출**: 네트워크 및 외부 시스템 오류

#### 적용된 Try-Catch 구조

##### 컨트롤러 레벨
```java
public ResponseEntity<?> createDesign(@Valid @RequestBody DesignCvo.DesignReqCvo reqCvo) {
    try {
        // 비즈니스 로직 실행
        return ResData.ACCEPTED(acceptResCvo, "설계 생성 접수 완료");
    } catch (Exception e) {
        log.error("보험 설계 생성 중 예상치 못한 오류 발생: {}", e.getMessage(), e);
        return ResData.INTERNAL_SERVER_ERROR(null, "설계 생성 중 오류가 발생했습니다. 잠시 후 다시 시도해주세요.");
    }
}
```

##### 서비스 레벨
```java
@Transactional
public String createDesignSync(DesignSvo.DesignInSvo inSvo) {
    try {
        // 데이터베이스 작업 및 비즈니스 로직
        return savedDesign.getDesignId();
    } catch (Exception e) {
        log.error("보험 설계 생성 중 시스템 오류 발생: {}", e.getMessage(), e);
        throw new SystemException("DESIGN_CREATE_FAILED", "보험 설계 생성 중 시스템 오류가 발생했습니다", e);
    }
}
```

##### 비동기 메서드
```java
@Async
@Transactional
public void processDesignAsync(String designId, List<String> coverageCds) {
    try {
        // 백그라운드 처리 로직
    } catch (Exception e) {
        log.error("비동기 설계 처리 실패: designId={}", designId, e);
        // 실패 상태 저장 및 복구 로직
    }
}
```

#### 오류 처리 계층

1. **컨트롤러**: 클라이언트 친화적 오류 메시지 반환
2. **서비스**: 비즈니스 로직 오류를 SystemException으로 변환
3. **GlobalExceptionHandler**: 중앙화된 예외 처리 및 로깅
4. **비동기 처리**: 백그라운드 작업 실패 시 상태 복구

#### 최악의 상황 대비

- **데이터베이스 연결 실패**: Connection pool 고갈, 네트워크 장애
- **메모리 부족**: OutOfMemoryError, GC 오버헤드
- **외부 API 실패**: 네트워크 타임아웃, 서비스 장애
- **파일 시스템 오류**: 디스크 공간 부족, 권한 문제
- **비동기 처리 실패**: 스레드 풀 고갈, 데드락 상황
- **트랜잭션 롤백 실패**: 데이터 일관성 문제

## 📊 샘플 데이터

시스템 시작 시 다음 샘플 데이터가 자동으로 로딩됩니다:

### 상품 정보
- **자동차종합보험** (기본보험료: 500,000원)
- **주택화재보험** (기본보험료: 300,000원)

### 담보 정보
- **자동차보험 담보**: 대인배상Ⅰ, 대물배상, 자기신체사고, 무보험차상해, 자차손해
- **화재보험 담보**: 화재배상, 자연재해, 도난보장, 배관누수

### 고객 정보
- **김철수** (CUST001)
- **이영희** (CUST002)
- **박민수** (CUST003)

## 🔧 개발 환경 설정

### IntelliJ IDEA 설정

1. **프로젝트 열기**: `File > Open` → 프로젝트 루트 선택
2. **Gradle 프로젝트로 인식**: 자동으로 Gradle 프로젝트로 인식됨
3. **JDK 설정**: Project Structure에서 Java 17 설정
4. **Run Configuration**: 
   - Main class: `com.openplan.app.AppApplication`
   - VM options: `-Dspring.profiles.active=dev`

### VS Code 설정

1. **확장 프로그램 설치**:
   - Extension Pack for Java
   - Spring Boot Extension Pack
   - Gradle for Java

2. **설정 파일** (`.vscode/settings.json`):
```json
{
  "java.configuration.updateBuildConfiguration": "automatic",
  "java.compile.nullAnalysis.mode": "automatic"
}
```

## 🚨 문제 해결

### 자주 발생하는 문제

#### 1. 포트 충돌
```bash
# 8080 포트 사용 중인 프로세스 확인
lsof -i :8080

# 프로세스 종료
kill -9 <PID>
```

#### 2. H2 콘솔 접속 불가
- URL에 마지막 슬래시 포함: `http://localhost:8080/h2-console/`
- 서버가 완전히 시작된 후 접속

#### 3. 빌드 실패
```bash
# Gradle 캐시 정리
./gradlew clean

# 의존성 새로고침
./gradlew --refresh-dependencies
```



**OpenAcademy** - 보험 상품 관리 시스템
