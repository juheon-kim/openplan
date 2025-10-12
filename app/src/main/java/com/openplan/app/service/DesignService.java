package com.openplan.app.service;

import com.openplan.app.vo.DesignCvo;
import com.openplan.app.vo.DesignSvo;
import com.openplan.common.dto.*;
import com.openplan.common.entity.*;
import com.openplan.common.enums.Status;
import com.openplan.common.exception.BusinessException;
import com.openplan.common.exception.ResourceNotFoundException;
import com.openplan.common.exception.SystemException;
import com.openplan.common.mapper.*;
import com.openplan.common.repository.*;
import com.openplan.common.util.CustomeModelMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

/**
 * 보험 설계 서비스
 */
@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class DesignService {

    private final TbDesignRepository designRepository;
    private final TbCustomerRepository customerRepository;
    private final TbProductRepository productRepository;
    private final TbCoverageRepository coverageRepository;
    private final TbDesignCoverageRepository designCoverageRepository;
    private final TbDesignCoverageHistoryRepository designCoverageHistoryRepository;
    private final CustomeModelMapper modelMapper;
    private final TbCommonRepository commonRepository;

    /**
     * 보험 설계 생성 (동기 - 즉시 설계 ID 반환)
     */
    @Transactional
    public String createDesignSync(DesignSvo.DesignInSvo inSvo) {
        log.info("보험 설계 생성 시작: {}", inSvo);

        try {
            // 1. 고객 정보 조회
            TbCustomer customerEntity = customerRepository.findById(inSvo.getCustomerId())
                    .orElseThrow(() -> new ResourceNotFoundException("고객", inSvo.getCustomerId()));

            // 2. 상품 정보 조회
            TbProduct productEntity = productRepository.findById(inSvo.getProductId())
                    .orElseThrow(() -> new ResourceNotFoundException("상품", inSvo.getProductId()));

            // 3. 설계 Entity 생성 (PENDING 상태로 초기 생성)
            TbDesign design = new TbDesign();
            design.setDesignId(generateDesignId());
            design.setDesignName(inSvo.getDesignName() != null ? inSvo.getDesignName() : productEntity.getProductName());
            design.setCustomer(customerEntity);
            design.setProduct(productEntity);
            design.setBasePremium(productEntity.getBasePremium());
            design.setTotalPremium(productEntity.getBasePremium()); // 초기값은 기본보험료
            design.setDesignStatus("PENDING");
            design.setIsActive("Y");
            design.setCreatedAt(Instant.now());
            design.setCreatedBy(inSvo.getCreatedBy() != null ? inSvo.getCreatedBy() : "system");
            design.setUpdatedAt(Instant.now());
            design.setUpdatedBy(inSvo.getCreatedBy() != null ? inSvo.getCreatedBy() : "system");

            // 4. 설계 저장
            TbDesign savedDesign = designRepository.save(design);
            
            log.info("보험 설계 생성 완료: designId={}", savedDesign.getDesignId());
            return savedDesign.getDesignId();
            
        } catch (Exception e) {
            log.error("보험 설계 생성 중 시스템 오류 발생: {}", e.getMessage(), e);
            throw new SystemException("DESIGN_CREATE_FAILED", "보험 설계 생성 중 시스템 오류가 발생했습니다", e);
        }
    }

    /**
     * 보험 설계 생성 (비동기) - 기존 메서드 유지
     */
    @Transactional
    public CompletableFuture<String> createDesign(DesignSvo.DesignInSvo inSvo) {
        String designId = createDesignSync(inSvo);
        return CompletableFuture.completedFuture(designId);
    }

    /**
     * 설계 상태 조회
     */
    public DesignSvo.StatusOutSvo getDesignStatus(String designId) {
        try {
            TbDesign designEntity = designRepository.findWithCustomerAndProductByDesignId(designId)
                    .orElseThrow(() -> new ResourceNotFoundException("설계", designId));
            TbDesignDto designDto = TbDesignMapper.INSTANCE.toDto(designEntity);

            return DesignSvo.StatusOutSvo.builder()
                    .designId(designDto.getDesignId())
                    .designStatus(designDto.getDesignStatus())
                    .processingMessage(designDto.getProcessingMessage())
                    .processingStartAt(designDto.getProcessingStartAt())
                    .processingEndAt(designDto.getProcessingEndAt())
                    .build();
                    
        } catch (Exception e) {
            log.error("설계 상태 조회 중 시스템 오류 발생: designId={}, error={}", designId, e.getMessage(), e);
            throw new SystemException("DESIGN_STATUS_GET_FAILED", "설계 상태 조회 중 시스템 오류가 발생했습니다", e);
        }
    }

    /**
     * 설계 상세 조회
     */
    public DesignSvo.DesignOutSvo getDesign(String designId) {
        try {
            TbDesign design = designRepository.findWithCustomerAndProductByDesignId(designId)
                    .orElseThrow(() -> new ResourceNotFoundException("설계", designId));

            // 담보 정보 조회 (Coverage 정보 포함)
            List<TbDesignCoverage> designCoverages = designCoverageRepository.findWithCoverageByDesignDesignId(designId);
            List<DesignCoverageResponse> coverageResponses = designCoverages.stream()
                    .map(this::convertToDesignCoverageResponse)
                    .collect(Collectors.toList());

            return DesignSvo.DesignOutSvo.builder()
                    .designId(design.getDesignId())
                    .customerId(design.getCustomer().getCustomerId())
                    .customerName(design.getCustomer().getCustomerName())
                    .productId(design.getProduct().getProductId())
                    .productName(design.getProduct().getProductName())
                    .designName(design.getDesignName())
                    .basePremium(design.getBasePremium())
                    .totalPremium(design.getTotalPremium())
                    .designStatus(design.getDesignStatus())
                    .processingMessage(design.getProcessingMessage())
                    .processingStartAt(design.getProcessingStartAt())
                    .processingEndAt(design.getProcessingEndAt())
                    .createdAt(design.getCreatedAt())
                    .updatedAt(design.getUpdatedAt())
                    .coverages(coverageResponses)
                    .build();
                    
        } catch (Exception e) {
            log.error("설계 상세 조회 중 시스템 오류 발생: designId={}, error={}", designId, e.getMessage(), e);
            throw new SystemException("DESIGN_GET_FAILED", "설계 상세 조회 중 시스템 오류가 발생했습니다", e);
        }
    }

    /**
     * 담보 변경
     */
    @Transactional
    public void updateCoverages(String designId, DesignCvo.UpdateReqCvo reqCvo) {
        log.info("담보 변경 시작: designId={}, coverageCds={}", designId, reqCvo.getCoverageCds());

        try {
            // 설계 정보 조회
            TbDesign designEntity = designRepository.findWithCustomerAndProductByDesignId(designId)
                    .orElseThrow(() -> new ResourceNotFoundException("설계", designId));
        TbDesignDto designDto = TbDesignDto.builder()
                .designId(designEntity.getDesignId())
                .customer(TbCustomerMapper.INSTANCE.toDto(designEntity.getCustomer()))
                .product(TbProductMapper.INSTANCE.toDto(designEntity.getProduct()))
                .basePremium(designEntity.getBasePremium())
                .designName(designEntity.getCustomer().getCustomerName())
                .designStatus(designEntity.getDesignStatus())
                .processingMessage(designEntity.getProcessingMessage())
                .processingStartAt(designEntity.getProcessingStartAt())
                .processingEndAt(designEntity.getProcessingEndAt())
                .isActive(designEntity.getIsActive())
                .createdAt(designEntity.getCreatedAt())
                .createdBy(designEntity.getCreatedBy())
                .updatedAt(designEntity.getUpdatedAt())
                .updatedBy(designEntity.getUpdatedBy())
                .build();

        if (!"COMPLETED".equals(designDto.getDesignStatus())) {
            throw new BusinessException("DESIGN_NOT_COMPLETED", "완료된 설계만 담보를 변경할 수 있습니다");
        }

        // 기존 담보 조회 (Coverage 정보 포함)
        List<TbDesignCoverage> existCoverEntityList =
                designCoverageRepository.findWithCoverageByDesignDesignId(designId);
        List<TbDesignCoverageDto> existCoverDtoList = TbDesignCoverageMapper.INSTANCE.toDtoList(existCoverEntityList);

        // 기존 담보 이력 테이블 저장
        List<TbDesignCoverageHistoryDto> coverHistDtoList = existCoverDtoList
                .stream()
                        .map(e-> TbDesignCoverageHistoryDto
                                .builder()
                                .dcHistoryId(generateDesignCoverageHistId())
                                .designId(designDto.getDesignId())
                                .designCoverageId(e.getDesignCoverageId())
                                .coverageType(e.getCoverageType())
                                .coverageId(e.getCoverage().getCoverageId())
                                .premium(e.getPremium())
                                .isSelected(e.getIsSelected())
                                .historyAction(e.getDesign().getDesignStatus())
                                .createdAt(e.getCreatedAt())
                                .createdBy(e.getCreatedBy())
                                .updatedAt(e.getUpdatedAt())
                                .updatedBy(e.getUpdatedBy())
                                .build())
                .toList();
        designCoverageHistoryRepository.saveAll(
                TbDesignCoverageHistoryMapper.INSTANCE.toEntityList(coverHistDtoList));

        // 기존 담보 삭제
        designCoverageRepository.deleteAll(existCoverEntityList);

        // 새로운 담보 추가
        BigDecimal totalAdditionalPremium = BigDecimal.ZERO;
        for (String coverageCd : reqCvo.getCoverageCds()) {
            TbCoverage coverage = coverageRepository.findByCoverageCodeAndIsAvailable(coverageCd, "Y")
                    .orElseThrow(() -> new ResourceNotFoundException("담보", coverageCd));
            TbCoverageDto coverageDto = TbCoverageMapper.INSTANCE.toDto(coverage);

            //변경 가능 담보 확인
            TbCommon commonEntity = commonRepository
                    .findByCodeValueAndParentCode(coverageCd, designDto.getProduct().getProductCode())
                    .orElseThrow(() -> new BusinessException("COVERAGE_NOT_AVAILABLE", "변경 가능 담보가 아닙니다: " + coverageCd));

            log.info("변경 가능 담보 확인 완료: codeValue={}", commonEntity.getCodeValue());

            TbDesignCoverageDto designCoverageDto = TbDesignCoverageDto
                    .builder()
                    .designCoverageId(generateDesignCoverageId())
                    .designId(designDto.getDesignId())
                    .coverage(coverage)
                    .design(designEntity)
                    .premium(coverage.getAdditionalPremium())
                    .coverageType("ADDITIONAL")
                    .isSelected("Y")
                    .createdAt(coverageDto.getCreatedAt())
                    .createdBy(reqCvo.getUpdatedBy() != null ? reqCvo.getUpdatedBy() : "system")
                    .updatedAt(Instant.now())
                    .updatedBy(reqCvo.getUpdatedBy() != null ? reqCvo.getUpdatedBy() : "system")
                    .build();
            designCoverageRepository.save(TbDesignCoverageMapper.INSTANCE.toEntity(designCoverageDto));
            totalAdditionalPremium = totalAdditionalPremium.add(coverage.getAdditionalPremium());
        }

            // 총 보험료 재계산
            designDto.setTotalPremium(totalAdditionalPremium);
            designDto.setUpdatedAt(Instant.now());
            designDto.setUpdatedBy(reqCvo.getUpdatedBy() != null ? reqCvo.getUpdatedBy() : "system");
            designRepository.save(modelMapper.mapping(designDto, TbDesign.class));
            log.info("담보 변경 완료: designId={}, totalPremium={}", designId, designDto.getTotalPremium());
            
        } catch (Exception e) {
            log.error("담보 변경 중 시스템 오류 발생: designId={}, error={}", designId, e.getMessage(), e);
            throw new SystemException("COVERAGE_UPDATE_FAILED", "담보 변경 중 시스템 오류가 발생했습니다", e);
        }
    }

    /**
     * 비동기 설계 처리
     */
    @Async
    @Transactional
    public void processDesignAsync(String designId, List<String> coverageCds) {
        log.info("비동기 설계 처리 시작: designId={}, coverageIds={}", designId, coverageCds);

        try {
            TbDesign design = designRepository.findById(designId)
                    .orElseThrow(() -> new ResourceNotFoundException("설계", designId));

            // 처리 시작 상태로 변경
            design.setDesignStatus("PROCESSING");
            design.setProcessingStartAt(Instant.now());
            designRepository.save(design);

            log.info("설계 처리 중: designId={}, 상태=PROCESSING", designId);

            // 설계 처리 로직 (시뮬레이션)
            Thread.sleep(3000); // 3초 대기

            // 담보 추가
            BigDecimal totalAdditionalPremium = BigDecimal.ZERO;
            if (coverageCds != null && !coverageCds.isEmpty()) {
                for (String coverageCd : coverageCds) {
                    TbCoverage coverage = coverageRepository.findByCoverageCodeAndIsAvailable(coverageCd, "Y")
                            .orElseThrow(() -> new ResourceNotFoundException("담보", coverageCd));

                    TbDesignCoverage designCoverage = new TbDesignCoverage();
                    designCoverage.setDesignCoverageId(generateDesignCoverageId());
                    designCoverage.setDesign(design);
                    designCoverage.setCoverage(coverage);
                    designCoverage.setCoverageType("ADDITIONAL");
                    designCoverage.setPremium(coverage.getAdditionalPremium());
                    designCoverage.setIsSelected("Y");
                    designCoverage.setCreatedAt(Instant.now());
                    designCoverage.setCreatedBy("system");
                    designCoverage.setUpdatedAt(Instant.now());
                    designCoverage.setUpdatedBy("system");

                    designCoverageRepository.save(designCoverage);
                    totalAdditionalPremium = totalAdditionalPremium.add(coverage.getAdditionalPremium());
                    
                    log.info("담보 추가 완료: coverageId={}, premium={}", coverageCd, coverage.getAdditionalPremium());
                }

                // 총 보험료 계산
                design.setTotalPremium(design.getBasePremium().add(totalAdditionalPremium));
                log.info("총 보험료 계산 완료: basePremium={}, additionalPremium={}, totalPremium={}", 
                        design.getBasePremium(), totalAdditionalPremium, design.getTotalPremium());
            }

            // 처리 완료 상태로 변경
            design.setDesignStatus(Status.COMPLETED.getKey());
            design.setProcessingMessage(Status.COMPLETED.getTitle());
            design.setProcessingEndAt(Instant.now());
            design.setUpdatedAt(Instant.now());
            designRepository.save(design);

            log.info("비동기 설계 처리 완료: designId={}, totalPremium={}", designId, design.getTotalPremium());

        } catch (Exception e) {
            log.error("비동기 설계 처리 실패: designId={}", designId, e);
            
            try {
                TbDesign design = designRepository.findById(designId).orElse(null);
                if (design != null) {
                    design.setDesignStatus("FAILED");
                    design.setProcessingMessage(e.getMessage());
                    design.setProcessingEndAt(Instant.now());
                    design.setUpdatedAt(Instant.now());
                    designRepository.save(design);
                }
            } catch (Exception saveException) {
                log.error("실패 상태 저장 중 오류: designId={}", designId, saveException);
                throw new SystemException("DESIGN_STATUS_SAVE_FAILED", "설계 상태 저장에 실패했습니다", saveException);
            }
        }
    }

    /**
     * 설계 담보 응답 변환
     */
    private DesignCoverageResponse convertToDesignCoverageResponse(TbDesignCoverage designCoverage) {
        TbCoverage coverage = designCoverage.getCoverage();
        return DesignCoverageResponse.builder()
                .coverageId(coverage.getCoverageId())
                .coverageCode(coverage.getCoverageCode())
                .coverageName(coverage.getCoverageName())
                .coverageType(designCoverage.getCoverageType())
                .premium(designCoverage.getPremium())
                .isSelected(designCoverage.getIsSelected())
                .description(coverage.getDescription())
                .build();
    }

    /**
     * 설계 ID 생성 (14자리 제한)
     * DB SEQUENCE 처리 필요
     */
    private String generateDesignId() {
        // 14자리 제한: D + 13자리 숫자
        long timestamp = System.currentTimeMillis();
        String id = "D" + String.format("%013d", timestamp % 10000000000000L);
        return id;
    }

    /**
     * 설계 담보 ID 생성 (14자리 제한)
     * DB SEQUENCE 처리 필요
     */
    private String generateDesignCoverageId() {
        // 14자리 제한: DC + 12자리 숫자
        long timestamp = System.currentTimeMillis();
        String id = "DC" + String.format("%012d", timestamp % 1000000000000L);
        return id;
    }

    private String generateDesignCoverageHistId() {
        // 14자리 제한: DC + 12자리 숫자
        long timestamp = System.currentTimeMillis();
        String id = "DCH" + String.format("%011d", timestamp % 100000000000L);
        return id;
    }
}


