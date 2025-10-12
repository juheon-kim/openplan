package com.openplan.common.mapper;

import com.openplan.common.dto.TbProductDto;
import com.openplan.common.entity.TbProduct;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * TbProduct Entity와 TbProductDto 간의 매핑을 담당하는 MapStruct 매퍼
 */
@Mapper(componentModel = "spring")
public interface TbProductMapper {
    
    TbProductMapper INSTANCE = Mappers.getMapper(TbProductMapper.class);

    /**
     * TbProduct 엔티티를 TbProductDto로 변환
     * @param product TbProduct 엔티티
     * @return TbProductDto
     */
    TbProductDto toDto(TbProduct product);

    /**
     * TbProductDto를 TbProduct 엔티티로 변환
     * @param productDto TbProductDto
     * @return TbProduct 엔티티
     */
    TbProduct toEntity(TbProductDto productDto);

    /**
     * TbProduct 엔티티 리스트를 TbProductDto 리스트로 변환
     * @param products TbProduct 엔티티 리스트
     * @return TbProductDto 리스트
     */
    List<TbProductDto> toDtoList(List<TbProduct> products);

    /**
     * TbProductDto 리스트를 TbProduct 엔티티 리스트로 변환
     * @param productDtos TbProductDto 리스트
     * @return TbProduct 엔티티 리스트
     */
    List<TbProduct> toEntityList(List<TbProductDto> productDtos);

    /**
     * TbProductDto의 정보로 기존 TbProduct 엔티티를 업데이트
     * @param productDto 업데이트할 정보가 담긴 TbProductDto
     * @param product 업데이트할 TbProduct 엔티티
     */
    void updateProductFromDto(TbProductDto productDto, @org.mapstruct.MappingTarget TbProduct product);
}
