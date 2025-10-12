package com.openplan.common.mapper;

import com.openplan.common.dto.TbDesignDto;
import com.openplan.common.entity.TbDesign;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * TbDesign Entity와 TbDesignDto 간의 매핑을 담당하는 MapStruct 매퍼
 */
@Mapper(componentModel = "spring", uses = {TbCustomerMapper.class})
public interface TbDesignMapper {
    
    TbDesignMapper INSTANCE = Mappers.getMapper(TbDesignMapper.class);

    /**
     * TbDesign 엔티티를 TbDesignDto로 변환
     * @param design TbDesign 엔티티
     * @return TbDesignDto
     */
    TbDesignDto toDto(TbDesign design);

    /**
     * TbDesignDto를 TbDesign 엔티티로 변환
     * @param designDto TbDesignDto
     * @return TbDesign 엔티티
     */
    TbDesign toEntity(TbDesignDto designDto);

    /**
     * TbDesign 엔티티 리스트를 TbDesignDto 리스트로 변환
     * @param designs TbDesign 엔티티 리스트
     * @return TbDesignDto 리스트
     */
    List<TbDesignDto> toDtoList(List<TbDesign> designs);

    /**
     * TbDesignDto 리스트를 TbDesign 엔티티 리스트로 변환
     * @param designDtos TbDesignDto 리스트
     * @return TbDesign 엔티티 리스트
     */
    List<TbDesign> toEntityList(List<TbDesignDto> designDtos);

    /**
     * TbDesignDto의 정보로 기존 TbDesign 엔티티를 업데이트
     * @param designDto 업데이트할 정보가 담긴 TbDesignDto
     * @param design 업데이트할 TbDesign 엔티티
     */
    void updateDesignFromDto(TbDesignDto designDto, @org.mapstruct.MappingTarget TbDesign design);
}
