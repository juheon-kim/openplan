package com.openplan.common.repository;

import com.openplan.common.entity.TbCoverage;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TbCoverageRepository extends JpaRepository<TbCoverage, String> {
    
    /**
     * 사용 가능한 담보 목록 조회
     */
    List<TbCoverage> findByIsAvailable(String isAvailable);
    List<TbCoverage> findByProductIdAndIsAvailable(String productId, String isAvailable);
    Optional<TbCoverage> findByCoverageCodeAndIsAvailable(String coverageCode, String isAvailable);


}