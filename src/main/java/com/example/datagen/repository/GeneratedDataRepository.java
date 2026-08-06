package com.example.datagen.repository;

import com.example.datagen.entity.GeneratedDataRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GeneratedDataRepository extends JpaRepository<GeneratedDataRecord, Long> {
}
