package com.bank.transfer.repository;

import com.bank.transfer.entity.Transfer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TransferRepository extends JpaRepository<Transfer, Long> {

    @Query(value = """
    SELECT * 
    FROM transfers 
    WHERE source_account = :accountNo 
       OR destination_account = :accountNo 
    ORDER BY created_at DESC
""", nativeQuery = true)
    
    List<Transfer> findAllByAccountNo(@Param("accountNo") String accountNo);
    }