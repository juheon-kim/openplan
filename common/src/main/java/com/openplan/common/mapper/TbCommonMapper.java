package com.openplan.common.mapper;

import com.openplan.common.dto.TbCommonDto;
import com.openplan.common.entity.TbCommon;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * TbCommon Entity와 TbCommonDto 간의 매핑을 담당하는 MapStruct 매퍼
 */
@Mapper(componentModel = "spring")
public interface TbCommonMapper {
    
    TbCommonMapper INSTANCE = Mappers.getMapper(TbCommonMapper.class);

    /**
     * TbCommon 엔티티를 TbCommonDto로 변환
     * @param common TbCommon 엔티티
     * @return TbCommonDto
     */
    TbCommonDto toDto(TbCommon common);

    /**
     * TbCommonDto를 TbCommon 엔티티로 변환
     * @param commonDto TbCommonDto
     * @return TbCommon 엔티티
     */
    TbCommon toEntity(TbCommonDto commonDto);

    /**
     * TbCommon 엔티티 리스트를 TbCommonDto 리스트로 변환
     * @param commons TbCommon 엔티티 리스트
     * @return TbCommonDto 리스트
     */
    List<TbCommonDto> toDtoList(List<TbCommon> commons);

    /**
     * TbCommonDto 리스트를 TbCommon 엔티티 리스트로 변환
     * @param commonDtos TbCommonDto 리스트
     * @return TbCommon 엔티티 리스트
     */
    List<TbCommon> toEntityList(List<TbCommonDto> commonDtos);

    /**
     * TbCommonDto의 정보로 기존 TbCommon 엔티티를 업데이트
     * @param commonDto 업데이트할 정보가 담긴 TbCommonDto
     * @param common 업데이트할 TbCommon 엔티티
     */
    void updateCommonFromDto(TbCommonDto commonDto, @org.mapstruct.MappingTarget TbCommon common);
}
