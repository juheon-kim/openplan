package com.openplan.common.dto;

import com.openplan.common.entity.TbCoverage;
import com.openplan.common.entity.TbProduct;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

/**
 * DTO for {@link TbProduct}
 */
@Builder
@AllArgsConstructor
@Getter
@Setter
@ToString
public class TbProductDto implements Serializable {
    @Size(max = 14)
    String productId;
    @NotNull
    @Size(max = 50)
    String productCode;
    @NotNull
    @Size(max = 100)
    String productName;
    @NotNull
    BigDecimal basePremium;
    @Size(max = 500)
    String description;
    String isActive;
    Instant createdAt;
    @NotNull
    @Size(max = 100)
    String createdBy;
    Instant updatedAt;
    @Size(max = 100)
    String updatedBy;
    private List<TbCoverageDto> availableCoverages;
}