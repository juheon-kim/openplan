package com.openplan.common.repository;

import com.openplan.common.entity.TbDesignCoverage;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TbDesignCoverageRepository extends JpaRepository<TbDesignCoverage, String> {
    
    /**
     * 설계 ID로 설계 담보 목록 조회
     */
    List<TbDesignCoverage> findByDesignDesignId(String designId);

    /**
     * 설계 ID로 설계 담보 목록 조회 (Coverage 정보 포함)
     */
    @EntityGraph(attributePaths = {"coverage"})
    List<TbDesignCoverage> findWithCoverageByDesignDesignId(String designId);

}