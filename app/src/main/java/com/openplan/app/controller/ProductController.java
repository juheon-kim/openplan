package com.openplan.app.controller;

import com.openplan.app.vo.ProductCvo;
import com.openplan.common.dto.CoverageResponse;
import com.openplan.app.service.ProductService;
import com.openplan.common.util.CustomeModelMapper;
import com.openplan.common.vo.ResData;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 상품 컨트롤러
 */
@Slf4j
@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
@Tag(name = "상품 관리", description = "보험 상품 조회 및 관리 API")
public class ProductController {

    private final ProductService productService;
    private final CustomeModelMapper modelMapper;

    /**
     * 상품 목록 조회
     */
    @GetMapping
    @Operation(
            summary = "상품 목록 조회", 
            description = """
                    활성화된 보험 상품 목록을 조회합니다.
                    
                    ## 응답 데이터
                    - 상품 기본 정보 (ID, 코드, 이름, 기본 보험료)
                    - 각 상품별 선택 가능한 담보 목록
                    - 담보별 추가 보험료 정보
                    
                    ## 사용 예시
                    설계 생성 전에 사용 가능한 상품과 담보를 확인할 때 사용합니다.
                    """)
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "상품 목록 조회 성공"),
            @ApiResponse(responseCode = "400", description = "잘못된 요청"),
            @ApiResponse(responseCode = "500", description = "서버 오류")
    })
    public ResponseEntity<?> getProducts() {
        try {
            log.info("상품 목록 조회 요청");

            //상품 목록 조회 서비스 호출
            List<ProductCvo.ProductResCvo> prdResCvoList =
                    productService.getProducts()
                            .stream()
                            .map(e -> ProductCvo.ProductResCvo.builder()
                                    .productId(e.getProductId())
                                    .productCode(e.getProductCode())
                                    .productName(e.getProductName())
                                    .basePremium(e.getBasePremium())
                                    .description(e.getDescription())
                                    .isActive(e.getIsActive())
                                    .createdAt(e.getCreatedAt())
                                    .updatedAt(e.getUpdatedAt())
                                    .availableCoverages(
                                            e.getAvailableCoverages()
                                                    .stream()
                                                    .map(g->
                                                            CoverageResponse.builder()
                                                                    .coverageId(g.getCoverageId())
                                                                    .coverageCode(g.getCoverageCode())
                                                                    .coverageName(g.getCoverageName())
                                                                    .additionalPremium(g.getAdditionalPremium())
                                                                    .description(g.getDescription())
                                                                    .isAvailable(g.getIsAvailable())
                                                                    .createdAt(g.getCreatedAt())
                                                                    .updatedAt(g.getUpdatedAt())
                                                                    .build()).toList())
                                    .build())
                            .toList();
            return ResData.SUCCESS(prdResCvoList, "상품 목록 조회 성공: count={}" + prdResCvoList.size());
            
        } catch (Exception e) {
            log.error("상품 목록 조회 중 예상치 못한 오류 발생: {}", e.getMessage(), e);
            return ResData.INTERNAL_SERVER_ERROR(null, "상품 목록 조회 중 오류가 발생했습니다. 잠시 후 다시 시도해주세요.");
        }
    }

    /**
     * 상품 상세 조회
     */
    @GetMapping("/{productId}")
    @Operation(
            summary = "상품 상세 조회", 
            description = """
                    특정 상품의 상세 정보를 조회합니다.
                    
                    ## 응답 데이터
                    - 상품 기본 정보 (ID, 코드, 이름, 기본 보험료, 설명)
                    - 선택 가능한 모든 담보 목록
                    - 각 담보의 추가 보험료 및 설명
                    
                    ## 사용 예시
                    특정 상품에 대해 자세한 정보가 필요할 때 사용합니다.
                    """)
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "상품 상세 조회 성공"),
            @ApiResponse(responseCode = "404", description = "상품을 찾을 수 없음"),
            @ApiResponse(responseCode = "400", description = "잘못된 요청"),
            @ApiResponse(responseCode = "500", description = "서버 오류")
    })
    public ResponseEntity<?> getProduct(
            @Parameter(description = "상품 ID", required = true)
            @PathVariable String productId) {
        try {
            log.info("상품 상세 조회 요청: productId={}", productId);

            ProductCvo.ProductResCvo product = modelMapper.mapping(
                    productService.getProduct(productId), ProductCvo.ProductResCvo.class);
            return ResData.SUCCESS(product, "상품 상세 조회 성공: productId={}" + productId);
            
        } catch (Exception e) {
            log.error("상품 상세 조회 중 예상치 못한 오류 발생: productId={}, error={}", productId, e.getMessage(), e);
            return ResData.INTERNAL_SERVER_ERROR(null, "상품 상세 조회 중 오류가 발생했습니다. 잠시 후 다시 시도해주세요.");
        }
    }
}
