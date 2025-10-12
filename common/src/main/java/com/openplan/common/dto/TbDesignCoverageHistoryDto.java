package com.openplan.common.dto;

import com.openplan.common.entity.TbDesignCoverageHistory;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;

/**
 * DTO for {@link TbDesignCoverageHistory}
 */
@Builder
@AllArgsConstructor
@Getter
@Setter
@ToString
public class TbDesignCoverageHistoryDto implements Serializable {
    @Size(max = 14)
    String dcHistoryId;
    @NotNull
    @Size(max = 14)
    String designCoverageId;
    @NotNull
    @Size(max = 14)
    String designId;
    @NotNull
    @Size(max = 14)
    String coverageId;
    @NotNull
    @Size(max = 20)
    String coverageType;
    @NotNull
    BigDecimal premium;
    @NotNull
    String isSelected;
    @NotNull
    @Size(max = 20)
    String historyAction;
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