package com.openplan.common.dto;

import com.openplan.common.entity.TbCoverage;
import com.openplan.common.entity.TbDesign;
import com.openplan.common.entity.TbDesignCoverage;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;

/**
 * DTO for {@link TbDesignCoverage}
 */
@Builder
@AllArgsConstructor
@Getter
@Setter
@ToString
public class TbDesignCoverageDto implements Serializable {
    @Size(max = 14)
    String designCoverageId;
    @NotNull
    @Size(max = 14)
    String designId;
//    @NotNull
//    @Size(max = 14)
//    String coverageId;
//    @NotNull
    @Size(max = 20)
    String coverageType;
    TbDesign design;
    TbCoverage coverage;
    @NotNull
    BigDecimal premium;
    @NotNull
    String isSelected;
    @NotNull
    Instant createdAt;
    @NotNull
    @Size(max = 100)
    String createdBy;
    @NotNull
    Instant updatedAt;
    @NotNull
    @Size(max = 100)
    String updatedBy;
}