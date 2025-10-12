package com.openplan.common.mapper;

import com.openplan.common.dto.TbDesignHistoryDto;
import com.openplan.common.entity.TbDesignHistory;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * TbDesignHistory Entity와 TbDesignHistoryDto 간의 매핑을 담당하는 MapStruct 매퍼
 */
@Mapper(componentModel = "spring")
public interface TbDesignHistoryMapper {
    
    TbDesignHistoryMapper INSTANCE = Mappers.getMapper(TbDesignHistoryMapper.class);

    /**
     * TbDesignHistory 엔티티를 TbDesignHistoryDto로 변환
     * @param designHistory TbDesignHistory 엔티티
     * @return TbDesignHistoryDto
     */
    TbDesignHistoryDto toDto(TbDesignHistory designHistory);

    /**
     * TbDesignHistoryDto를 TbDesignHistory 엔티티로 변환
     * @param designHistoryDto TbDesignHistoryDto
     * @return TbDesignHistory 엔티티
     */
    TbDesignHistory toEntity(TbDesignHistoryDto designHistoryDto);

    /**
     * TbDesignHistory 엔티티 리스트를 TbDesignHistoryDto 리스트로 변환
     * @param designHistories TbDesignHistory 엔티티 리스트
     * @return TbDesignHistoryDto 리스트
     */
    List<TbDesignHistoryDto> toDtoList(List<TbDesignHistory> designHistories);

    /**
     * TbDesignHistoryDto 리스트를 TbDesignHistory 엔티티 리스트로 변환
     * @param designHistoryDtos TbDesignHistoryDto 리스트
     * @return TbDesignHistory 엔티티 리스트
     */
    List<TbDesignHistory> toEntityList(List<TbDesignHistoryDto> designHistoryDtos);

    /**
     * TbDesignHistoryDto의 정보로 기존 TbDesignHistory 엔티티를 업데이트
     * @param designHistoryDto 업데이트할 정보가 담긴 TbDesignHistoryDto
     * @param designHistory 업데이트할 TbDesignHistory 엔티티
     */
    void updateDesignHistoryFromDto(TbDesignHistoryDto designHistoryDto, @org.mapstruct.MappingTarget TbDesignHistory designHistory);
}
