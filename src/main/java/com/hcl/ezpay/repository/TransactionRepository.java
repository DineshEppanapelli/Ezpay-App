package com.hcl.ezpay.repository;



import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;


import com.hcl.ezpay.entity.TransactionEntity;


public interface TransactionRepository extends JpaRepository<TransactionEntity, String> {


    List<TransactionEntity> findBySendersAccountNumber(Long accountNumber);


    List<TransactionEntity> findByReciversAccountNumber(Long accountNumber);


    List<TransactionEntity> findBySendersAccountNumberOrReciversAccountNumber(Long senderAccNo, Long receiverAccNo);

    
    Page<TransactionEntity>

    findBySendersAccountNumberOrReciversAccountNumberOrderByPaymentTimeDesc(

            Long senderAccount,

            Long receiverAccount,

            Pageable pageable);
    
    Page<TransactionEntity> findAllByOrderByPaymentTimeDesc(Pageable pageable);
     
     
}
 