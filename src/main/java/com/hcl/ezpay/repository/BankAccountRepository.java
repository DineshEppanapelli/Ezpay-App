package com.hcl.ezpay.repository;
 
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.hcl.ezpay.entity.BankAccountEntity;
 
/**
* Repository interface for BankAccountEntity.
*
* This interface provides database operations for the BANK_ACCOUNT table.
* By extending JpaRepository, it automatically provides CRUD operations
* such as save, update, delete, findById, and findAll.
*
* No additional custom query methods are currently defined.
*
* @author HCL
* @version 1.0
*/
public interface BankAccountRepository extends JpaRepository<BankAccountEntity, Long> {
	@Query(value = "SELECT ACCOUNT_SEQ.NEXTVAL FROM DUAL", nativeQuery = true)
	Long getNextAccountNumber();
	 
	Optional<BankAccountEntity> findByUserId(String userId);
	Optional<BankAccountEntity> findByAccountNumberAndIfscCode(long accountNumber,String ifscCode);
	Optional<BankAccountEntity> findByUpiId(String upiId);
	
}
 