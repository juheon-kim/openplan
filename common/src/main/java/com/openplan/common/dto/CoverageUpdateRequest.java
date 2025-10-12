package com.openplan.common.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.io.Serializable;
import java.util.List;

/**
 * 담보 변경 요청 DTO
 */
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@Schema(description = "담보 변경 요청")
public class CoverageUpdateRequest implements Serializable {
    
    @NotNull(message = "담보 ID 목록은 필수입니다")
    @Schema(description = "선택된 담보 ID 목록", example = "[\"COV001\", \"COV002\"]", required = true)
    private List<String> coverageIds;

    @Schema(description = "수정자", example = "admin")
    private String updatedBy;
}


