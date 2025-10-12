# 보험 상품 관리 시스템

## 📋 프로젝트 개요
보험 상품과 담보를 효율적으로 관리하기 위한 데이터베이스 시스템입니다.

## 🗂️ 테이블 구조

### 1. TB_COMMON (공통 코드 테이블)
코드를 중앙에서 관리하는 테이블입니다.

| 컬럼명 | 타입 | 설명 |
|--------|------|------|
| CODE_ID | VARCHAR(14) | PK, yyyyMMdd + 00 + 4자리 숫자 |
| CODE_TYPE | VARCHAR(50) | 코드 유형 (PRODUCT, COVERAGE) |
| CODE_VALUE | VARCHAR(50) | 코드 값 (4자리 숫자) |
| CODE_NAME | VARCHAR(100) | 코드 명칭 |
| DESCRIPTION | VARCHAR(500) | 설명 |
| PARENT_CODE | VARCHAR(50) | 상위 코드 |
| SORT_ORDER | INT | 정렬 순서 |
| IS_ACTIVE | CHAR(1) | 활성화 여부 (Y/N) |
| CREATED_AT | TIMESTAMP | 생성일시 |
| CREATED_BY | VARCHAR(100) | 생성자 |
| UPDATED_AT | TIMESTAMP | 수정일시 |
| UPDATED_BY | VARCHAR(100) | 수정자 |

### 2. TB_PRODUCT (보험 상품 테이블)
보험 상품의 기본 정보를 관리합니다.

| 컬럼명 | 타입 | 설명 |
|--------|------|------|
| PRODUCT_ID | VARCHAR(14) | PK, yyyyMMdd + 01 + 4자리 숫자 |
| PRODUCT_CODE | VARCHAR(50) | 상품 코드 (UNIQUE) |
| PRODUCT_NAME | VARCHAR(100) | 상품명 |
| BASE_PREMIUM | DECIMAL(10,2) | 기본 보험료 |
| DESCRIPTION | VARCHAR(500) | 상품 설명 |
| IS_ACTIVE | CHAR(1) | 활성화 여부 (Y/N) |
| CREATED_AT | TIMESTAMP | 생성일시 |
| CREATED_BY | VARCHAR(100) | 생성자 |
| UPDATED_AT | TIMESTAMP | 수정일시 |
| UPDATED_BY | VARCHAR(100) | 수정자 |

### 3. TB_COVERAGE (담보 테이블)
기본담보와 선택담보를 통합 관리합니다.

| 컬럼명 | 타입 | 설명 |
|--------|------|------|
| COVERAGE_ID | VARCHAR(14) | PK, yyyyMMdd + 02 + 4자리 숫자 |
| PRODUCT_ID | VARCHAR(14) | FK, 상품 ID |
| COVERAGE_CODE | VARCHAR(50) | 담보 코드 |
| COVERAGE_NAME | VARCHAR(100) | 담보명 |
| ADDITIONAL_PREMIUM | DECIMAL(10,2) | 추가 보험료 |
| DESCRIPTION | VARCHAR(500) | 담보 설명 |
| IS_AVAILABLE | CHAR(1) | 이용 가능 여부 (Y/N) |
| CREATED_AT | TIMESTAMP | 생성일시 |
| CREATED_BY | VARCHAR(100) | 생성자 |
| UPDATED_AT | TIMESTAMP | 수정일시 |
| UPDATED_BY | VARCHAR(100) | 수정자 |

## 🔢 코드 체계

### 코드 유형 (CODE_TYPE)
- **PRODUCT**: 보험 상품 코드
- **COVERAGE**: 담보 코드

### 코드 값 규칙 (4자리 숫자)
- **1xxx**: 상품 코드
    - 1001: 자동차종합보험
    - 1002: 주택화재보험

- **2xxx**: 담보 코드
    - 2001-2005: 자동차보험 담보
    - 2006-2009: 화재보험 담보

## 📊 등록된 상품 정보

### 자동차종합보험 (1001)
- **기본 보험료**: 500,000원
- **기본 담보** (추가 보험료 0원)
    - 2001: 대인배상Ⅰ
    - 2002: 대물배상
    - 2003: 자기신체사고
- **선택 담보**
    - 2004: 무보험차상해 (+50,000원)
    - 2005: 자차손해 (+200,000원)
- **전체 가입 시**: 750,000원

### 주택화재보험 (1002)
- **기본 보험료**: 300,000원
- **기본 담보** (추가 보험료 0원)
    - 2006: 화재배상
    - 2007: 자연재해
- **선택 담보**
    - 2008: 도난보장 (+40,000원)
    - 2009: 배관누수 (+25,000원)
- **전체 가입 시**: 365,000원

## 🔗 테이블 관계
```
TB_COMMON (코드 관리)
    ↓ (참조)
TB_PRODUCT ←→ TB_COVERAGE
    (1:N)
```

- TB_COVERAGE.PRODUCT_ID → TB_PRODUCT.PRODUCT_ID (FK, CASCADE DELETE)
- TB_COVERAGE.COVERAGE_CODE → TB_COMMON.CODE_VALUE (참조)
- TB_PRODUCT.PRODUCT_CODE → TB_COMMON.CODE_VALUE (참조)

## 📑 인덱스
- **TB_COMMON**
    - IDX_COMMON_TYPE: CODE_TYPE
    - IDX_COMMON_VALUE: CODE_TYPE, CODE_VALUE
    - IDX_COMMON_PARENT: PARENT_CODE

- **TB_PRODUCT**
    - IDX_PRODUCT_CODE: PRODUCT_CODE
    - IDX_PRODUCT_ACTIVE: IS_ACTIVE

- **TB_COVERAGE**
    - IDX_COVERAGE_PRODUCT: PRODUCT_ID
    - IDX_COVERAGE_AVAILABLE: IS_AVAILABLE

## 🔄 시퀀스
- SEQ_COMMON_ID: TB_COMMON의 CODE_ID 생성용
- SEQ_PRODUCT_ID: TB_PRODUCT의 PRODUCT_ID 생성용
- SEQ_COVERAGE_ID: TB_COVERAGE의 COVERAGE_ID 생성용

## 💡 주요 특징

### 1. 중앙 집중식 코드 관리
- TB_COMMON 테이블에서 모든 코드를 통합 관리
- 코드 추가/변경 시 유연한 대응 가능
- 코드 간 계층 구조 관리 (PARENT_CODE)

### 2. 담보 유형 통합
- 기본담보와 선택담보를 하나의 테이블로 관리
- ADDITIONAL_PREMIUM으로 구분 (기본담보: 0원, 선택담보: 추가금액)

### 3. 확장성
- 첫 번째 숫자로 코드 유형 식별
- 각 유형당 최대 1000개 코드 관리 가능
- 새로운 상품/담보 추가 용이

### 4. 이력 관리
- CREATED_AT, CREATED_BY, UPDATED_AT, UPDATED_BY로 변경 이력 추적
- IS_ACTIVE, IS_AVAILABLE로 논리적 삭제 지원

## 📝 사용 예시

### 상품별 담보 조회
```sql
SELECT 
    p.PRODUCT_NAME,
    p.BASE_PREMIUM AS '기본보험료',
    c.COVERAGE_NAME AS '담보명',
    c.ADDITIONAL_PREMIUM AS '추가보험료',
    cm.CODE_NAME AS '코드명'
FROM TB_PRODUCT p
LEFT JOIN TB_COVERAGE c ON p.PRODUCT_ID = c.PRODUCT_ID
LEFT JOIN TB_COMMON cm ON c.COVERAGE_CODE = cm.CODE_VALUE 
WHERE p.PRODUCT_CODE = '1001'
ORDER BY cm.SORT_ORDER;
```

### 코드 유형별 조회
```sql
-- 상품 코드 조회
SELECT * FROM TB_COMMON 
WHERE CODE_TYPE = 'PRODUCT' 
ORDER BY SORT_ORDER;

-- 담보 코드 조회
SELECT * FROM TB_COMMON 
WHERE CODE_TYPE = 'COVERAGE' 
ORDER BY PARENT_CODE, SORT_ORDER;
```

## 🚀 설치 방법
1. SQL 스크립트 실행
2. 테이블 생성 확인
3. 샘플 데이터 INSERT 실행
4. 조회 쿼리로 데이터 확인

## ⚠️ 주의사항
- PRODUCT_ID, COVERAGE_ID는 날짜 기반으로 생성 (yyyyMMdd + 구분자 + 일련번호)
- CASCADE DELETE 설정으로 상품 삭제 시 관련 담보 자동 삭제
- CODE_VALUE는 CODE_TYPE 내에서 유일해야 함 (UNIQUE 제약)
- 논리적 삭제를 위해 IS_ACTIVE, IS_AVAILABLE 사용 권장