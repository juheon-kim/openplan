package com.openplan.common.dto;

import com.openplan.common.entity.TbDesignHistory;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;

/**
 * DTO for {@link TbDesignHistory}
 */
@Builder
@AllArgsConstructor
@Getter
@Setter
@ToString
public class TbDesignHistoryDto implements Serializable {
    @Size(max = 14)
    String designHistoryId;
    @NotNull
    @Size(max = 14)
    String designId;
    @NotNull
    @Size(max = 14)
    String customerId;
    @NotNull
    @Size(max = 14)
    String productId;
    @NotNull
    @Size(max = 100)
    String designName;
    @NotNull
    BigDecimal basePremium;
    @NotNull
    BigDecimal totalPremium;
    @NotNull
    @Size(max = 20)
    String designStatus;
    @Size(max = 500)
    String errorMessage;
    Instant processingStartAt;
    Instant processingEndAt;
    @NotNull
    String isActive;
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