package com.openplan.common.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.io.Serializable;

/**
 * 담보 변경 응답 DTO
 */
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@Schema(description = "담보 변경 응답")
public class CoverageUpdateResponse implements Serializable {
    
    @Schema(description = "설계 ID", example = "DESIGN001")
    private String designId;

    @Schema(description = "상태", example = "SUCCESS")
    private String status;

    @Schema(description = "메시지", example = "담보가 성공적으로 변경되었습니다")
    private String message;
}


