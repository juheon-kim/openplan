package com.openplan.common.dto;

import com.openplan.common.entity.TbCoverage;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;

/**
 * DTO for {@link TbCoverage}
 */
@Builder
@AllArgsConstructor
@Getter
@Setter
@ToString
public class TbCoverageDto implements Serializable {
    @Size(max = 14)
    String coverageId;
    @NotNull
    @Size(max = 50)
    String coverageCode;
    @NotNull
    @Size(max = 100)
    String coverageName;
    BigDecimal additionalPremium;
    @Size(max = 500)
    String description;
    String isAvailable;
    Instant createdAt;
    @NotNull
    @Size(max = 100)
    String createdBy;
    Instant updatedAt;
    @Size(max = 100)
    String updatedBy;
}