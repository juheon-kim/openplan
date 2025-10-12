package com.openplan.app.config;

import com.openplan.common.entity.*;
import com.openplan.common.repository.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Arrays;
import java.util.List;

/**
 * 메모리 모드에서 초기 데이터를 로딩하는 DataLoader
 * README.md의 테이블 구조와 샘플 데이터를 기반으로 작성
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {

    private final TbCommonRepository commonRepository;
    private final TbProductRepository productRepository;
    private final TbCoverageRepository coverageRepository;
    private final TbCustomerRepository customerRepository;

    @Override
    public void run(String... args) throws Exception {
        log.info("=== 초기 데이터 로딩 시작 ===");
        
        // 1. 공통 코드 데이터 로딩
        loadCommonCodes();
        
        // 2. 상품 데이터 로딩
        loadProducts();
        
        // 3. 담보 데이터 로딩
        loadCoverages();
        
        // 4. 고객 데이터 로딩
        loadCustomers();
        
        log.info("=== 초기 데이터 로딩 완료 ===");
    }

    /**
     * 공통 코드 데이터 로딩
     */
    private void loadCommonCodes() {
        log.info("공통 코드 데이터 로딩 중...");
        
        List<TbCommon> commonCodes = Arrays.asList(
            // 상품 코드
            createCommon("2024101100001", "PRODUCT", "1001", "자동차종합보험", "자동차 관련 종합 보험 상품", null, 1, "Y"),
            createCommon("2024101100002", "PRODUCT", "1002", "주택화재보험", "주택 화재 및 자연재해 보험 상품", null, 2, "Y"),
            
            // 자동차보험 담보 코드
            createCommon("2024101100003", "COVERAGE", "2001", "대인배상Ⅰ", "대인배상보험 1종", "1001", 1, "Y"),
            createCommon("2024101100004", "COVERAGE", "2002", "대물배상", "대물배상보험", "1001", 2, "Y"),
            createCommon("2024101100005", "COVERAGE", "2003", "자기신체사고", "자기신체사고보험", "1001", 3, "Y"),
            createCommon("2024101100006", "COVERAGE", "2004", "무보험차상해", "무보험차상해보험", "1001", 4, "Y"),
            createCommon("2024101100007", "COVERAGE", "2005", "자차손해", "자차손해보험", "1001", 5, "Y"),
            
            // 화재보험 담보 코드
            createCommon("2024101100008", "COVERAGE", "2006", "화재배상", "화재배상보험", "1002", 1, "Y"),
            createCommon("2024101100009", "COVERAGE", "2007", "자연재해", "자연재해보험", "1002", 2, "Y"),
            createCommon("2024101100010", "COVERAGE", "2008", "도난보장", "도난보장보험", "1002", 3, "Y"),
            createCommon("2024101100011", "COVERAGE", "2009", "배관누수", "배관누수보험", "1002", 4, "Y")
        );
        
        commonRepository.saveAll(commonCodes);
        log.info("공통 코드 {} 개 로딩 완료", commonCodes.size());
    }

    /**
     * 상품 데이터 로딩
     */
    private void loadProducts() {
        log.info("상품 데이터 로딩 중...");
        
        List<TbProduct> products = Arrays.asList(
            createProduct("2024101101001", "1001", "자동차종합보험", new BigDecimal("500000"), "자동차 관련 종합 보험 상품", "Y"),
            createProduct("2024101101002", "1002", "주택화재보험", new BigDecimal("300000"), "주택 화재 및 자연재해 보험 상품", "Y")
        );
        
        productRepository.saveAll(products);
        log.info("상품 {} 개 로딩 완료", products.size());
    }

    /**
     * 담보 데이터 로딩
     */
    private void loadCoverages() {
        log.info("담보 데이터 로딩 중...");
        
        List<TbCoverage> coverages = Arrays.asList(
            // 자동차보험 담보 (기본 담보 - 추가 보험료 0원)
            createCoverage("2024101102001", "2024101101001", "2001", "대인배상Ⅰ", new BigDecimal("0"), "대인배상보험 1종", "Y"),
            createCoverage("2024101102002", "2024101101001", "2002", "대물배상", new BigDecimal("0"), "대물배상보험", "Y"),
            createCoverage("2024101102003", "2024101101001", "2003", "자기신체사고", new BigDecimal("0"), "자기신체사고보험", "Y"),
            
            // 자동차보험 담보 (선택 담보 - 추가 보험료 있음)
            createCoverage("2024101102004", "2024101101001", "2004", "무보험차상해", new BigDecimal("50000"), "무보험차상해보험", "Y"),
            createCoverage("2024101102005", "2024101101001", "2005", "자차손해", new BigDecimal("200000"), "자차손해보험", "Y"),
            
            // 화재보험 담보 (기본 담보 - 추가 보험료 0원)
            createCoverage("2024101102006", "2024101101002", "2006", "화재배상", new BigDecimal("0"), "화재배상보험", "Y"),
            createCoverage("2024101102007", "2024101101002", "2007", "자연재해", new BigDecimal("0"), "자연재해보험", "Y"),
            
            // 화재보험 담보 (선택 담보 - 추가 보험료 있음)
            createCoverage("2024101102008", "2024101101002", "2008", "도난보장", new BigDecimal("40000"), "도난보장보험", "Y"),
            createCoverage("2024101102009", "2024101101002", "2009", "배관누수", new BigDecimal("25000"), "배관누수보험", "Y")
        );
        
        coverageRepository.saveAll(coverages);
        log.info("담보 {} 개 로딩 완료", coverages.size());
    }

    /**
     * 고객 데이터 로딩
     */
    private void loadCustomers() {
        log.info("고객 데이터 로딩 중...");
        
        List<TbCustomer> customers = Arrays.asList(
            createCustomer("2024101103001", "CUST001", "김철수", "19850115", "M", "010-1234-5678", "kim@example.com", "서울시 강남구", "Y"),
            createCustomer("2024101103002", "CUST002", "이영희", "19880322", "F", "010-2345-6789", "lee@example.com", "서울시 서초구", "Y"),
            createCustomer("2024101103003", "CUST003", "박민수", "19920510", "M", "010-3456-7890", "park@example.com", "서울시 송파구", "Y")
        );
        
        customerRepository.saveAll(customers);
        log.info("고객 {} 개 로딩 완료", customers.size());
    }

    /**
     * 공통 코드 생성 헬퍼 메서드
     */
    private TbCommon createCommon(String codeId, String codeType, String codeValue, String codeName, 
                                 String description, String parentCode, Integer sortOrder, String isActive) {
        TbCommon common = new TbCommon();
        common.setCodeId(codeId);
        common.setCodeType(codeType);
        common.setCodeValue(codeValue);
        common.setCodeName(codeName);
        common.setDescription(description);
        common.setParentCode(parentCode);
        common.setSortOrder(sortOrder != null ? sortOrder : 0);
        common.setIsActive(isActive != null ? isActive : "Y");
        common.setCreatedAt(Instant.now());
        common.setCreatedBy("SYSTEM");
        common.setUpdatedAt(Instant.now());
        common.setUpdatedBy("SYSTEM");
        return common;
    }

    /**
     * 상품 생성 헬퍼 메서드
     */
    private TbProduct createProduct(String productId, String productCode, String productName, 
                                   BigDecimal basePremium, String description, String isActive) {
        TbProduct product = new TbProduct();
        product.setProductId(productId);
        product.setProductCode(productCode);
        product.setProductName(productName);
        product.setBasePremium(basePremium);
        product.setDescription(description);
        product.setIsActive(isActive != null ? isActive : "Y");
        product.setCreatedAt(Instant.now());
        product.setCreatedBy("SYSTEM");
        product.setUpdatedAt(Instant.now());
        product.setUpdatedBy("SYSTEM");
        return product;
    }

    /**
     * 담보 생성 헬퍼 메서드
     */
    private TbCoverage createCoverage(String coverageId, String productId, String coverageCode, 
                                     String coverageName, BigDecimal additionalPremium, String description, String isAvailable) {
        TbCoverage coverage = new TbCoverage();
        coverage.setCoverageId(coverageId);
        coverage.setProductId(productId);
        coverage.setCoverageCode(coverageCode);
        coverage.setCoverageName(coverageName);
        coverage.setAdditionalPremium(additionalPremium != null ? additionalPremium : BigDecimal.ZERO);
        coverage.setDescription(description);
        coverage.setIsAvailable(isAvailable != null ? isAvailable : "Y");
        coverage.setCreatedAt(Instant.now());
        coverage.setCreatedBy("SYSTEM");
        coverage.setUpdatedAt(Instant.now());
        coverage.setUpdatedBy("SYSTEM");
        return coverage;
    }

    /**
     * 고객 생성 헬퍼 메서드
     */
    private TbCustomer createCustomer(String customerId, String customerCode, String customerName, 
                                     String birthDate, String gender, String phoneNumber, String email, 
                                     String address, String isActive) {
        TbCustomer customer = new TbCustomer();
        customer.setCustomerId(customerId);
        customer.setCustomerNo(customerCode);
        customer.setCustomerName(customerName);
        customer.setBirthDate(birthDate);
        customer.setGender(gender);
        customer.setPhoneNumber(phoneNumber);
        customer.setEmail(email);
        customer.setAddress(address);
        customer.setIsActive(isActive != null ? isActive : "Y");
        customer.setCreatedAt(Instant.now());
        customer.setCreatedBy("SYSTEM");
        customer.setUpdatedAt(Instant.now());
        customer.setUpdatedBy("SYSTEM");
        return customer;
    }
}
