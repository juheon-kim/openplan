package com.openplan.common.dto;

import com.openplan.common.entity.TbCommon;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.io.Serializable;
import java.time.Instant;

/**
 * DTO for {@link TbCommon}
 */
@Builder
@AllArgsConstructor
@Getter
@Setter
@ToString
public class TbCommonDto implements Serializable {
    @Size(max = 14)
    String codeId;
    @NotNull
    @Size(max = 50)
    String codeType;
    @NotNull
    @Size(max = 50)
    String codeValue;
    @NotNull
    @Size(max = 100)
    String codeName;
    @Size(max = 500)
    String description;
    @Size(max = 50)
    String parentCode;
    Integer sortOrder;
    String isActive;
    Instant createdAt;
    @NotNull
    @Size(max = 100)
    String createdBy;
    Instant updatedAt;
    @Size(max = 100)
    String updatedBy;
}