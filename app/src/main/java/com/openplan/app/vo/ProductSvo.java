package com.openplan.app.vo;

import com.openplan.common.dto.CoverageResponse;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

/**
 * 상품 서비스 VO
 * 호출 서비스: ProductService
 */
public class ProductSvo {

    @Builder
    @AllArgsConstructor
    @NoArgsConstructor
    @Getter
    @Setter
    @ToString
    public static class ProductOutSvo {
        @Schema(description = "상품 ID", example = "PROD001")
        private String productId;

        @Schema(description = "상품 코드", example = "LIFE_INSURANCE")
        private String productCode;

        @Schema(description = "상품명", example = "종신보험")
        private String productName;

        @Schema(description = "기본 보험료", example = "100000.00")
        private BigDecimal basePremium;

        @Schema(description = "상품 설명", example = "평생 보장하는 종신보험 상품입니다")
        private String description;

        @Schema(description = "활성 상태", example = "Y")
        private String isActive;

        @Schema(description = "생성일시", example = "2024-01-01T09:00:00Z")
        private Instant createdAt;

        @Schema(description = "수정일시", example = "2024-01-01T10:00:00Z")
        private Instant updatedAt;

        @Schema(description = "사용 가능한 담보 목록")
        private List<CoverageResponse> availableCoverages;
    }
}