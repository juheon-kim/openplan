package com.openplan.common.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * 설계 담보 응답 DTO
 */
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@Schema(description = "설계 담보 응답")
public class DesignCoverageResponse implements Serializable {
    
    @Schema(description = "담보 ID", example = "COV001")
    private String coverageId;

    @Schema(description = "담보 코드", example = "DEATH")
    private String coverageCode;

    @Schema(description = "담보명", example = "사망보험금")
    private String coverageName;

    @Schema(description = "담보 유형", example = "BASIC")
    private String coverageType;

    @Schema(description = "보험료", example = "50000.00")
    private BigDecimal premium;

    @Schema(description = "선택 여부", example = "Y")
    private String isSelected;

    @Schema(description = "설명", example = "사망 시 지급되는 보험금")
    private String description;
}


