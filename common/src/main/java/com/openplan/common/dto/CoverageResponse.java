package com.openplan.common.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;

/**
 * 담보 응답 DTO
 */
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@Schema(description = "담보 응답")
public class CoverageResponse implements Serializable {
    
    @Schema(description = "담보 ID", example = "COV001")
    private String coverageId;

    @Schema(description = "담보 코드", example = "DEATH")
    private String coverageCode;

    @Schema(description = "담보명", example = "사망보험금")
    private String coverageName;

    @Schema(description = "추가 보험료", example = "50000.00")
    private BigDecimal additionalPremium;

    @Schema(description = "담보 설명", example = "사망 시 지급되는 보험금")
    private String description;

    @Schema(description = "사용 가능 여부", example = "Y")
    private String isAvailable;

    @Schema(description = "생성일시", example = "2024-01-01T09:00:00Z")
    private Instant createdAt;

    @Schema(description = "수정일시", example = "2024-01-01T10:00:00Z")
    private Instant updatedAt;
}


