package com.openplan.common.dto;

import com.openplan.common.entity.TbDesign;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;

/**
 * DTO for {@link TbDesign}
 */
@Builder
@AllArgsConstructor
@Getter
@Setter
@ToString
public class TbDesignDto implements Serializable {
    @Size(max = 14)
    String designId;
    @NotNull
    TbCustomerDto customer;
    @NotNull
    TbProductDto product;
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
    String processingMessage;
    Instant processingStartAt;
    Instant processingEndAt;
    @NotNull
    String isActive;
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