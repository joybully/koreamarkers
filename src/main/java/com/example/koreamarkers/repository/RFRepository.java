package com.example.koreamarkers.repository;

import com.example.koreamarkers.entity.RF;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface RFRepository extends JpaRepository<RF, Long> {
    @Query("SELECT r.location.name, COUNT(r) FROM RF r GROUP BY r.location.name")
    List<Object[]> countByLocation();
    
    @Query("SELECT r.installationDate, COUNT(r) FROM RF r GROUP BY r.installationDate ORDER BY r.installationDate")
    List<Object[]> countByInstallationDate();
    
    long countByInstallationDate(LocalDate date);
}
