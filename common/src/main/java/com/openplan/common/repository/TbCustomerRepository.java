package com.openplan.common.repository;

import com.openplan.common.entity.TbCustomer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TbCustomerRepository extends JpaRepository<TbCustomer, String> {
}