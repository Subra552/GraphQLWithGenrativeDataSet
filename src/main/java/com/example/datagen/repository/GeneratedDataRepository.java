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
           "(:minAmount IS NULL OR r.amount >= :minAmount) AND " +
           "(:maxAmount IS NULL OR r.amount < :maxAmount) AND " +
           "(cast(:startDate as timestamp) IS NULL OR r.createdAt >= :startDate) AND " +
           "(cast(:endDate as timestamp) IS NULL OR r.createdAt < :endDate)")
    Page<GeneratedDataRecord> findWithFilters(
            @Param("id") Long id,
            @Param("referenceCode") String referenceCode,
            @Param("status") String status,
            @Param("minAmount") BigDecimal minAmount,
            @Param("maxAmount") BigDecimal maxAmount,
            @Param("startDate") java.time.LocalDateTime startDate,
            @Param("endDate") java.time.LocalDateTime endDate,
            Pageable pageable);
}
