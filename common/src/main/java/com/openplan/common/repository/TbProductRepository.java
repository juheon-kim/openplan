package com.openplan.common.repository;

import com.openplan.common.entity.TbProduct;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TbProductRepository extends JpaRepository<TbProduct, String> {
    
    /**
     * 활성 상태인 상품 목록 조회
     */
    List<TbProduct> findByIsActive(String isActive);

    Optional<TbProduct> findAllByProductId(String productId);

}