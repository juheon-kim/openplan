package com.openplan.common.mapper;

import com.openplan.common.dto.TbDesignCoverageDto;
import com.openplan.common.entity.TbDesignCoverage;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * TbDesignCoverage Entity와 TbDesignCoverageDto 간의 매핑을 담당하는 MapStruct 매퍼
 */
@Mapper(componentModel = "spring", uses = {TbDesignMapper.class, TbCoverageMapper.class})
public interface TbDesignCoverageMapper {
    
    TbDesignCoverageMapper INSTANCE = Mappers.getMapper(TbDesignCoverageMapper.class);

    /**
     * TbDesignCoverage 엔티티를 TbDesignCoverageDto로 변환
     * @param designCoverage TbDesignCoverage 엔티티
     * @return TbDesignCoverageDto
     */
    TbDesignCoverageDto toDto(TbDesignCoverage designCoverage);

    /**
     * TbDesignCoverageDto를 TbDesignCoverage 엔티티로 변환
     * @param designCoverageDto TbDesignCoverageDto
     * @return TbDesignCoverage 엔티티
     */
    TbDesignCoverage toEntity(TbDesignCoverageDto designCoverageDto);

    /**
     * TbDesignCoverage 엔티티 리스트를 TbDesignCoverageDto 리스트로 변환
     * @param designCoverages TbDesignCoverage 엔티티 리스트
     * @return TbDesignCoverageDto 리스트
     */
    List<TbDesignCoverageDto> toDtoList(List<TbDesignCoverage> designCoverages);

    /**
     * TbDesignCoverageDto 리스트를 TbDesignCoverage 엔티티 리스트로 변환
     * @param designCoverageDtos TbDesignCoverageDto 리스트
     * @return TbDesignCoverage 엔티티 리스트
     */
    List<TbDesignCoverage> toEntityList(List<TbDesignCoverageDto> designCoverageDtos);

    /**
     * TbDesignCoverageDto의 정보로 기존 TbDesignCoverage 엔티티를 업데이트
     * @param designCoverageDto 업데이트할 정보가 담긴 TbDesignCoverageDto
     * @param designCoverage 업데이트할 TbDesignCoverage 엔티티
     */
    void updateDesignCoverageFromDto(TbDesignCoverageDto designCoverageDto, @org.mapstruct.MappingTarget TbDesignCoverage designCoverage);
}
