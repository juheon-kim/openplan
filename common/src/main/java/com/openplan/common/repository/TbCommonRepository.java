package com.openplan.common.repository;

import com.openplan.common.entity.TbCommon;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TbCommonRepository extends JpaRepository<TbCommon, String> {

    Optional<TbCommon> findByCodeId(String codeId);

    Optional<TbCommon> findByCodeValueAndParentCode(String codeValue, String parentCode);
}