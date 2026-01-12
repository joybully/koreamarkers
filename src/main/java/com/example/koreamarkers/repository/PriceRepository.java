package com.example.koreamarkers.repository;

import com.example.koreamarkers.entity.Price;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PriceRepository extends JpaRepository<Price, Long> {
    Optional<Price> findByMembershipGradeAndDeviceType(String membershipGrade, String deviceType);
    List<Price> findByMembershipGrade(String membershipGrade);
}
