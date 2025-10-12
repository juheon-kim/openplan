package com.openplan.common.mapper;

import com.openplan.common.dto.TbDesignCoverageHistoryDto;
import com.openplan.common.entity.TbDesignCoverageHistory;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * TbDesignCoverageHistory Entity와 TbDesignCoverageHistoryDto 간의 매핑을 담당하는 MapStruct 매퍼
 */
@Mapper(componentModel = "spring")
public interface TbDesignCoverageHistoryMapper {
    
    TbDesignCoverageHistoryMapper INSTANCE = Mappers.getMapper(TbDesignCoverageHistoryMapper.class);

    /**
     * TbDesignCoverageHistory 엔티티를 TbDesignCoverageHistoryDto로 변환
     * @param designCoverageHistory TbDesignCoverageHistory 엔티티
     * @return TbDesignCoverageHistoryDto
     */
    TbDesignCoverageHistoryDto toDto(TbDesignCoverageHistory designCoverageHistory);

    /**
     * TbDesignCoverageHistoryDto를 TbDesignCoverageHistory 엔티티로 변환
     * @param designCoverageHistoryDto TbDesignCoverageHistoryDto
     * @return TbDesignCoverageHistory 엔티티
     */
    TbDesignCoverageHistory toEntity(TbDesignCoverageHistoryDto designCoverageHistoryDto);

    /**
     * TbDesignCoverageHistory 엔티티 리스트를 TbDesignCoverageHistoryDto 리스트로 변환
     * @param designCoverageHistories TbDesignCoverageHistory 엔티티 리스트
     * @return TbDesignCoverageHistoryDto 리스트
     */
    List<TbDesignCoverageHistoryDto> toDtoList(List<TbDesignCoverageHistory> designCoverageHistories);

    /**
     * TbDesignCoverageHistoryDto 리스트를 TbDesignCoverageHistory 엔티티 리스트로 변환
     * @param designCoverageHistoryDtos TbDesignCoverageHistoryDto 리스트
     * @return TbDesignCoverageHistory 엔티티 리스트
     */
    List<TbDesignCoverageHistory> toEntityList(List<TbDesignCoverageHistoryDto> designCoverageHistoryDtos);

    /**
     * TbDesignCoverageHistoryDto의 정보로 기존 TbDesignCoverageHistory 엔티티를 업데이트
     * @param designCoverageHistoryDto 업데이트할 정보가 담긴 TbDesignCoverageHistoryDto
     * @param designCoverageHistory 업데이트할 TbDesignCoverageHistory 엔티티
     */
    void updateDesignCoverageHistoryFromDto(TbDesignCoverageHistoryDto designCoverageHistoryDto, @org.mapstruct.MappingTarget TbDesignCoverageHistory designCoverageHistory);
}
