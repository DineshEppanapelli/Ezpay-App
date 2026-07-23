package com.hcl.ezpay.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.hcl.ezpay.entity.BillEntity;

@Repository

public interface BillRepository

        extends JpaRepository<BillEntity, Long> {


    List<BillEntity> findByUserId(String userId);


}
 
