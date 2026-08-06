package com.example.datagen.repository;

import com.example.datagen.entity.GeneratedDataRecord;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;

@Repository
public interface GeneratedDataRepository extends JpaRepository<GeneratedDataRecord, Long> {
    Page<GeneratedDataRecord> findByStatus(String status, Pageable pageable);

    @Query("SELECT r FROM GeneratedDataRecord r WHERE " +
           "(:id IS NULL OR r.id = :id) AND " +
           "(:referenceCode IS NULL OR r.referenceCode LIKE %:referenceCode%) AND " +
           "(:status IS NULL OR r.status = :status) AND " +
           "(:amount IS NULL OR r.amount = :amount)")
    Page<GeneratedDataRecord> findWithFilters(
            @Param("id") Long id,
            @Param("referenceCode") String referenceCode,
            @Param("status") String status,
            @Param("amount") BigDecimal amount,
            Pageable pageable);
}
