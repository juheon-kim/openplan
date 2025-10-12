package com.openplan.app.vo;

import com.openplan.common.dto.DesignCoverageResponse;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

/**
 * 보험 설계 생성 요청 DTO
 */
public class DesignSvo implements Serializable {

    @Builder
    @AllArgsConstructor
    @NoArgsConstructor
    @Getter
    @Setter
    @ToString
    @Schema(description = "보험 설계 생성 요청")
    public static class DesignInSvo implements Serializable {

        @NotBlank(message = "고객 ID는 필수입니다")
        @Size(max = 14, message = "고객 ID는 14자를 초과할 수 없습니다")
        @Schema(description = "고객 ID", example = "CUST001", required = true)
        private String customerId;

        @NotBlank(message = "상품 ID는 필수입니다")
        @Size(max = 14, message = "상품 ID는 14자를 초과할 수 없습니다")
        @Schema(description = "상품 ID", example = "PROD001", required = true)
        private String productId;

        @NotBlank(message = "설계명은 필수입니다")
        @Size(max = 100, message = "설계명은 100자를 초과할 수 없습니다")
        @Schema(description = "설계명", example = "종신보험 설계", required = true)
        private String designName;

        @Schema(description = "선택된 담보 ID 목록", example = "[\"COV001\", \"COV002\"]")
        private List<String> coverageIds;

        @Schema(description = "생성자", example = "admin")
        private String createdBy;
    }

    @Builder
    @AllArgsConstructor
    @NoArgsConstructor
    @Getter
    @Setter
    @ToString
    @Schema(description = "설계 상태 응답")
    public static class StatusOutSvo implements Serializable {

        @Schema(description = "설계 ID", example = "DESIGN001")
        private String designId;

        @Schema(description = "설계 상태", example = "PROCESSING", allowableValues = {"PENDING", "PROCESSING", "COMPLETED", "FAILED"})
        private String designStatus;

        @Schema(description = "처리 메시지", example = "담보 정보가 올바르지 않습니다")
        private String processingMessage;

        @Schema(description = "처리 시작 시간", example = "2024-01-01T10:00:00Z")
        private Instant processingStartAt;

        @Schema(description = "처리 완료 시간", example = "2024-01-01T10:05:00Z")
        private Instant processingEndAt;
    }

    @Builder
    @AllArgsConstructor
    @NoArgsConstructor
    @Getter
    @Setter
    @ToString
    @Schema(description = "보험 설계 응답")
    public static class DesignOutSvo implements Serializable {

        @Schema(description = "설계 ID", example = "DESIGN001")
        private String designId;

        @Schema(description = "고객 ID", example = "CUST001")
        private String customerId;

        @Schema(description = "고객명", example = "홍길동")
        private String customerName;

        @Schema(description = "상품 ID", example = "PROD001")
        private String productId;

        @Schema(description = "상품명", example = "종신보험")
        private String productName;

        @Schema(description = "설계명", example = "종신보험 설계")
        private String designName;

        @Schema(description = "기본 보험료", example = "100000.00")
        private BigDecimal basePremium;

        @Schema(description = "총 보험료", example = "150000.00")
        private BigDecimal totalPremium;

        @Schema(description = "설계 상태", example = "COMPLETED", allowableValues = {"PENDING", "PROCESSING", "COMPLETED", "FAILED"})
        private String designStatus;

        @Schema(description = "처리 메시지", example = "담보 정보가 올바르지 않습니다")
        private String processingMessage;

        @Schema(description = "처리 시작 시간", example = "2024-01-01T10:00:00Z")
        private Instant processingStartAt;

        @Schema(description = "처리 완료 시간", example = "2024-01-01T10:05:00Z")
        private Instant processingEndAt;

        @Schema(description = "생성일시", example = "2024-01-01T09:00:00Z")
        private Instant createdAt;

        @Schema(description = "수정일시", example = "2024-01-01T10:05:00Z")
        private Instant updatedAt;

        @Schema(description = "선택된 담보 목록")
        private List<DesignCoverageResponse> coverages;
    }
}
