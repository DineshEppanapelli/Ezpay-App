package com.hcl.ezpay.repository;


import java.util.Optional;


import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.data.jpa.repository.Query;


import com.hcl.ezpay.entity.UserEntity;


public interface UserRepository extends JpaRepository<UserEntity, String> {


    @Query(value = "SELECT user_seq.NEXTVAL FROM dual", nativeQuery = true)

    Long getNextSequenceValue();


    Optional<UserEntity> findByUserEmail(String userEmail);


    boolean existsByUserEmail(String userEmail);


    long countByIsActive(Boolean isActive);


}
 