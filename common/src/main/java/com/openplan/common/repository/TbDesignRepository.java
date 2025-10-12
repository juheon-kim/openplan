package com.openplan.common.repository;

import com.openplan.common.entity.TbDesign;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TbDesignRepository extends JpaRepository<TbDesign, String> {
    
    @EntityGraph(attributePaths = {"customer", "product"})
    Optional<TbDesign> findWithCustomerAndProductByDesignId(String designId);
}