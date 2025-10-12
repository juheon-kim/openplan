package com.openplan.common.mapper;

import com.openplan.common.dto.TbCustomerDto;
import com.openplan.common.entity.TbCustomer;
import org.mapstruct.Mapper;

import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * TbCustomer Entity와 TbCustomerDto 간의 매핑을 담당하는 MapStruct 매퍼
 */
@Mapper(componentModel = "spring")
public interface TbCustomerMapper {
    
    TbCustomerMapper INSTANCE = Mappers.getMapper(TbCustomerMapper.class);

    /**
     * TbCustomer 엔티티를 TbCustomerDto로 변환
     * @param customer TbCustomer 엔티티
     * @return TbCustomerDto
     */
    TbCustomerDto toDto(TbCustomer customer);

    /**
     * TbCustomerDto를 TbCustomer 엔티티로 변환
     * @param customerDto TbCustomerDto
     * @return TbCustomer 엔티티
     */
    TbCustomer toEntity(TbCustomerDto customerDto);

    /**
     * TbCustomer 엔티티 리스트를 TbCustomerDto 리스트로 변환
     * @param customers TbCustomer 엔티티 리스트
     * @return TbCustomerDto 리스트
     */
    List<TbCustomerDto> toDtoList(List<TbCustomer> customers);

    /**
     * TbCustomerDto 리스트를 TbCustomer 엔티티 리스트로 변환
     * @param customerDtos TbCustomerDto 리스트
     * @return TbCustomer 엔티티 리스트
     */
    List<TbCustomer> toEntityList(List<TbCustomerDto> customerDtos);

    /**
     * TbCustomerDto의 정보로 기존 TbCustomer 엔티티를 업데이트
     * @param customerDto 업데이트할 정보가 담긴 TbCustomerDto
     * @param customer 업데이트할 TbCustomer 엔티티
     */
    void updateCustomerFromDto(TbCustomerDto customerDto, @org.mapstruct.MappingTarget TbCustomer customer);
}
