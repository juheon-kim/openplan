package com.openplan.app.controller;

import com.openplan.app.vo.DesignCvo;
import com.openplan.app.vo.DesignSvo;
import com.openplan.common.dto.*;
import com.openplan.app.service.DesignService;
import com.openplan.common.enums.Status;
import com.openplan.common.util.CustomeModelMapper;
import com.openplan.common.vo.ResData;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * 보험 설계 컨트롤러
 */
@Slf4j
@RestController
@RequestMapping("/api/v1/designs")
@RequiredArgsConstructor
@Tag(name = "보험 설계", description = "보험 설계 관련 API")
public class DesignController {

    private final DesignService designService;
    private final CustomeModelMapper modelMapper;

    /**
     * 보험 설계 생성 (비동기)
     */
    @PostMapping
    @Operation(
            summary = "보험 설계 생성", 
            description = """
                    비동기로 보험 설계를 생성합니다.
                    
                    ## 비동기 처리 흐름
                    1. 클라이언트 요청 → 즉시 202 Accepted 응답
                    2. 백그라운드에서 설계 처리 진행
                    3. 클라이언트는 상태 조회 API로 진행상태 확인
                    4. 처리 완료 후 결과 조회 가능
                    
                    ## 요청 데이터
                    - 고객 ID, 상품 ID, 설계명
                    - 선택할 담보 코드 목록
                    - 생성자 정보
                    
                    ## 응답 데이터
                    - 설계 ID (상태 조회용)
                    - 현재 상태 (PENDING)
                    """)
    @ApiResponses(value = {
            @ApiResponse(responseCode = "202", description = "설계 생성 요청 접수"),
            @ApiResponse(responseCode = "400", description = "잘못된 요청 데이터"),
            @ApiResponse(responseCode = "404", description = "고객 또는 상품을 찾을 수 없음"),
            @ApiResponse(responseCode = "500", description = "서버 오류")
    })
    public ResponseEntity<?> createDesign(
            @Valid @RequestBody DesignCvo.DesignReqCvo reqCvo) {
        
        log.info("보험 설계 생성 요청: {}", reqCvo);

        try {
            // 1. 즉시 설계 ID 생성 및 PENDING 상태로 저장
            String designId = designService.createDesignSync(
                    modelMapper.mapping(reqCvo, DesignSvo.DesignInSvo.class)
            );

            // 2. 비동기로 설계 처리 시작 (백그라운드에서 실행)
            designService.processDesignAsync(designId, reqCvo.getCoverageCdList());

            // 3. 즉시 202 Accepted 응답 반환
            DesignCvo.AcceptResCvo acceptResCvo = DesignCvo.AcceptResCvo.builder()
                    .designId(designId)
                    .status(Status.PENDING.getTitle())
                    .build();

            return ResData.ACCEPTED(acceptResCvo, "설계 생성 접수 완료");
            
        } catch (Exception e) {
            log.error("보험 설계 생성 중 예상치 못한 오류 발생: {}", e.getMessage(), e);
            return ResData.INTERNAL_SERVER_ERROR(null, "설계 생성 중 오류가 발생했습니다. 잠시 후 다시 시도해주세요.");
        }
    }

    /**
     * 설계 상태 조회
     */
    @GetMapping("/{designId}/status")
    @Operation(
            summary = "설계 상태 조회", 
            description = """
                    설계의 현재 처리 상태를 조회합니다.
                    
                    ## 상태 종류
                    - **PENDING**: 설계 생성 요청 접수됨
                    - **PROCESSING**: 설계 처리 중
                    - **COMPLETED**: 설계 처리 완료
                    - **FAILED**: 설계 처리 실패
                    
                    ## 응답 데이터
                    - 설계 ID
                    - 현재 상태
                    - 처리 메시지
                    - 처리 시작/종료 시간
                    
                    ## 사용 예시
                    설계 생성 후 주기적으로 호출하여 처리 완료 여부를 확인합니다.
                    """)
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "상태 조회 성공"),
            @ApiResponse(responseCode = "404", description = "설계를 찾을 수 없음"),
            @ApiResponse(responseCode = "400", description = "잘못된 요청"),
            @ApiResponse(responseCode = "500", description = "서버 오류")
    })
    public ResponseEntity<?> getDesignStatus(
            @Parameter(description = "설계 ID", required = true)
            @PathVariable String designId) {
        
        log.info("설계 상태 조회: designId={}", designId);

        try {
            DesignCvo.StatusResCvo statusResCvo = modelMapper
                    .mapping(designService.getDesignStatus(designId), DesignCvo.StatusResCvo.class);

            return ResData.SUCCESS(statusResCvo, "설계 상태 조회 성공: designId={}" +  designId);
            
        } catch (Exception e) {
            log.error("설계 상태 조회 중 예상치 못한 오류 발생: designId={}, error={}", designId, e.getMessage(), e);
            return ResData.INTERNAL_SERVER_ERROR(null, "설계 상태 조회 중 오류가 발생했습니다. 잠시 후 다시 시도해주세요.");
        }
    }

    /**
     * 설계 상세 조회
     */
    @GetMapping("/{designId}")
    @Operation(
            summary = "설계 상세 조회", 
            description = """
                    설계의 상세 정보를 조회합니다.
                    
                    ## 응답 데이터
                    - 설계 기본 정보 (ID, 이름, 상태)
                    - 고객 정보 (ID, 이름)
                    - 상품 정보 (ID, 이름, 기본 보험료)
                    - 보험료 정보 (기본 보험료, 총 보험료)
                    - 선택된 담보 목록 (담보명, 추가 보험료)
                    - 처리 시간 정보
                    
                    ## 사용 예시
                    설계 처리 완료 후 최종 결과를 확인할 때 사용합니다.
                    """)
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "상세 조회 성공"),
            @ApiResponse(responseCode = "404", description = "설계를 찾을 수 없음"),
            @ApiResponse(responseCode = "400", description = "잘못된 요청"),
            @ApiResponse(responseCode = "500", description = "서버 오류")
    })
    public ResponseEntity<?> getDesign(
            @Parameter(description = "설계 ID", required = true)
            @PathVariable String designId) {
        
        log.info("설계 상세 조회: designId={}", designId);

        try {
            DesignCvo.DesignResCvo designResCvo =
                    modelMapper.mapping(designService.getDesign(designId),  DesignCvo.DesignResCvo.class);
            return ResData.SUCCESS(designResCvo, "설계 상세 조회 성공: designId={}" +  designId);
            
        } catch (Exception e) {
            log.error("설계 상세 조회 중 예상치 못한 오류 발생: designId={}, error={}", designId, e.getMessage(), e);
            return ResData.INTERNAL_SERVER_ERROR(null, "설계 상세 조회 중 오류가 발생했습니다. 잠시 후 다시 시도해주세요.");
        }
    }

    /**
     * 담보 변경
     */
    @PutMapping("/{designId}/coverages")
    @Operation(
            summary = "담보 변경", 
            description = """
                    완료된 설계의 담보를 변경합니다.
                    
                    ## 제약사항
                    - **COMPLETED** 상태의 설계만 담보 변경 가능
                    - 기존 담보는 이력으로 저장됨
                    - 새로운 담보로 교체됨
                    - 총 보험료가 자동 재계산됨
                    
                    ## 요청 데이터
                    - 변경할 담보 코드 목록
                    - 변경자 정보
                    
                    ## 응답 데이터
                    - 설계 ID
                    - 변경 상태
                    - 결과 메시지
                    
                    ## 사용 예시
                    설계 완료 후 고객 요청에 따라 담보를 변경할 때 사용합니다.
                    """)
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "담보 변경 성공"),
            @ApiResponse(responseCode = "400", description = "잘못된 요청 데이터"),
            @ApiResponse(responseCode = "404", description = "설계 또는 담보를 찾을 수 없음"),
            @ApiResponse(responseCode = "409", description = "설계 상태 오류 (완료되지 않은 설계)"),
            @ApiResponse(responseCode = "500", description = "서버 오류")
    })
    public ResponseEntity<CoverageUpdateResponse> updateCoverages(
            @Parameter(description = "설계 ID", required = true)
            @PathVariable String designId,
            @Valid @RequestBody DesignCvo.UpdateReqCvo reqCvo) {
        
        log.info("담보 변경 요청: designId={}, request={}", designId, reqCvo);

        try {
            designService.updateCoverages(designId, reqCvo);

            CoverageUpdateResponse response = CoverageUpdateResponse.builder()
                    .designId(designId)
                    .status("SUCCESS")
                    .message("담보가 성공적으로 변경되었습니다")
                    .build();

            return ResponseEntity.ok(response);
            
        } catch (Exception e) {
            log.error("담보 변경 중 예상치 못한 오류 발생: designId={}, error={}", designId, e.getMessage(), e);
            
            CoverageUpdateResponse errorResponse = CoverageUpdateResponse.builder()
                    .designId(designId)
                    .status("ERROR")
                    .message("담보 변경 중 오류가 발생했습니다. 잠시 후 다시 시도해주세요.")
                    .build();
            
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
        }
    }
}
