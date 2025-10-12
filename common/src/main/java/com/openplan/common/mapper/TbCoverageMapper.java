package com.openplan.common.mapper;

import com.openplan.common.dto.TbCoverageDto;
import com.openplan.common.entity.TbCoverage;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * TbCoverage Entity와 TbCoverageDto 간의 매핑을 담당하는 MapStruct 매퍼
 */
@Mapper(componentModel = "spring")
public interface TbCoverageMapper {
    
    TbCoverageMapper INSTANCE = Mappers.getMapper(TbCoverageMapper.class);

    /**
     * TbCoverage 엔티티를 TbCoverageDto로 변환
     * @param coverage TbCoverage 엔티티
     * @return TbCoverageDto
     */
    TbCoverageDto toDto(TbCoverage coverage);

    /**
     * TbCoverageDto를 TbCoverage 엔티티로 변환
     * @param coverageDto TbCoverageDto
     * @return TbCoverage 엔티티
     */
    TbCoverage toEntity(TbCoverageDto coverageDto);

    /**
     * TbCoverage 엔티티 리스트를 TbCoverageDto 리스트로 변환
     * @param coverages TbCoverage 엔티티 리스트
     * @return TbCoverageDto 리스트
     */
    List<TbCoverageDto> toDtoList(List<TbCoverage> coverages);

    /**
     * TbCoverageDto 리스트를 TbCoverage 엔티티 리스트로 변환
     * @param coverageDtos TbCoverageDto 리스트
     * @return TbCoverage 엔티티 리스트
     */
    List<TbCoverage> toEntityList(List<TbCoverageDto> coverageDtos);

    /**
     * TbCoverageDto의 정보로 기존 TbCoverage 엔티티를 업데이트
     * @param coverageDto 업데이트할 정보가 담긴 TbCoverageDto
     * @param coverage 업데이트할 TbCoverage 엔티티
     */
    void updateCoverageFromDto(TbCoverageDto coverageDto, @org.mapstruct.MappingTarget TbCoverage coverage);
}
