package com.openplan.app.service;

import com.openplan.app.vo.ProductSvo;
import com.openplan.common.dto.*;
import com.openplan.common.entity.*;
import com.openplan.common.exception.BusinessException;
import com.openplan.common.exception.ResourceNotFoundException;
import com.openplan.common.exception.SystemException;
import com.openplan.common.repository.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 상품 서비스
 */
@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ProductService {

    private final TbProductRepository productRepository;

    /**
     * 상품 목록 조회
     */
    public List<ProductSvo.ProductOutSvo> getProducts() {
        log.info("상품 목록 조회");

        try {
            // 상품 목록 조회
            List<TbProduct> productEntity = productRepository.findByIsActive("Y");
            if (productEntity.isEmpty()) {
                throw new BusinessException("NO_PRODUCTS_AVAILABLE", "조회 가능한 상품이 없습니다.");
            }

            // 컨트롤러에 반환
            return productEntity.stream()
                    .map(e-> ProductSvo.ProductOutSvo.builder()
                            .productId(e.getProductId())
                            .productCode(e.getProductCode())
                            .productName(e.getProductName())
                            .description(e.getDescription())
                            .isActive(e.getIsActive())
                            .basePremium(e.getBasePremium())
                            .createdAt(e.getCreatedAt())
                            .updatedAt(e.getUpdatedAt())
                            .availableCoverages(e.getAvailableCoverages()
                                    .stream()
                                    .map(g -> CoverageResponse.builder()
                                            .coverageId(g.getCoverageId())
                                            .coverageCode(g.getCoverageCode())
                                            .coverageName(g.getCoverageName())
                                            .additionalPremium(g.getAdditionalPremium())
                                            .description(g.getDescription())
                                            .isAvailable(g.getIsAvailable())
                                            .createdAt(g.getCreatedAt())
                                            .updatedAt(g.getUpdatedAt())
                                            .build()).toList()
                            )
                            .build())
                    .toList();
                    
        } catch (Exception e) {
            log.error("상품 목록 조회 중 시스템 오류 발생: {}", e.getMessage(), e);
            throw new SystemException("PRODUCT_LIST_GET_FAILED", "상품 목록 조회 중 시스템 오류가 발생했습니다", e);
        }
    }

    /**
     * 상품 상세 조회
     */
    public ProductSvo.ProductOutSvo getProduct(String productId) {
        log.info("상품 상세 조회: productId={}", productId);

        try {
            // ID로 상품 조회
            TbProduct product = productRepository.findById(productId)
                    .orElseThrow(() -> new ResourceNotFoundException("상품", productId));

            // 컨트롤러에 반환
            return ProductSvo.ProductOutSvo.builder()
                    .productId(product.getProductId())
                    .productCode(product.getProductCode())
                    .productName(product.getProductName())
                    .basePremium(product.getBasePremium())
                    .description(product.getDescription())
                    .isActive(product.getIsActive())
                    .createdAt(product.getCreatedAt())
                    .updatedAt(product.getUpdatedAt())
                    .availableCoverages(product.getAvailableCoverages()
                            .stream()
                            .map(g -> CoverageResponse.builder()
                                    .coverageId(g.getCoverageId())
                                    .coverageCode(g.getCoverageCode())
                                    .coverageName(g.getCoverageName())
                                    .additionalPremium(g.getAdditionalPremium())
                                    .description(g.getDescription())
                                    .isAvailable(g.getIsAvailable())
                                    .createdAt(g.getCreatedAt())
                                    .updatedAt(g.getUpdatedAt())
                                    .build()).toList()
                    ).build();
                    
        } catch (Exception e) {
            log.error("상품 상세 조회 중 시스템 오류 발생: productId={}, error={}", productId, e.getMessage(), e);
            throw new SystemException("PRODUCT_GET_FAILED", "상품 상세 조회 중 시스템 오류가 발생했습니다", e);
        }
    }
}
