package com.example.koreamarkers.service;

import com.example.koreamarkers.dto.DashboardStatsResponse;
import com.example.koreamarkers.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class DashboardService {
    private final LocationRepository locationRepository;
    private final PriceRepository priceRepository;
    private final RFRepository rfRepository;
    private final RFIDRepository rfidRepository;

    @Autowired
    public DashboardService(LocationRepository locationRepository,
                            PriceRepository priceRepository,
                            RFRepository rfRepository,
                            RFIDRepository rfidRepository) {
        this.locationRepository = locationRepository;
        this.priceRepository = priceRepository;
        this.rfRepository = rfRepository;
        this.rfidRepository = rfidRepository;
    }

    public DashboardStatsResponse getDashboardStats() {
        DashboardStatsResponse response = new DashboardStatsResponse();

        // 지역별 개수
        List<DashboardStatsResponse.LocationCount> locationCounts = new ArrayList<>();
        List<String> locations = Arrays.asList("울산", "대구", "광주", "서울");
        
        for (String locationName : locations) {
            DashboardStatsResponse.LocationCount count = new DashboardStatsResponse.LocationCount();
            count.setLocation(locationName);
            
            Long rfCount = rfRepository.findAll().stream()
                .filter(rf -> rf.getLocation().getName().equals(locationName))
                .count();
            Long rfidCount = rfidRepository.findAll().stream()
                .filter(rfid -> rfid.getLocation().getName().equals(locationName))
                .count();
            
            count.setRfCount(rfCount);
            count.setRfidCount(rfidCount);
            locationCounts.add(count);
        }
        response.setLocationCounts(locationCounts);

        // 멤버십별 가격
        List<DashboardStatsResponse.PriceInfo> prices = new ArrayList<>();
        List<String> membershipGrades = Arrays.asList("BASIC", "PREMIUM", "VIP");
        
        for (String grade : membershipGrades) {
            DashboardStatsResponse.PriceInfo priceInfo = new DashboardStatsResponse.PriceInfo();
            priceInfo.setMembershipGrade(grade);
            
            priceRepository.findByMembershipGradeAndDeviceType(grade, "RF")
                .ifPresent(price -> priceInfo.setRfPrice(price.getPrice()));
            priceRepository.findByMembershipGradeAndDeviceType(grade, "RFID")
                .ifPresent(price -> priceInfo.setRfidPrice(price.getPrice()));
            
            prices.add(priceInfo);
        }
        response.setPrices(prices);

        // 날짜별 개수
        Map<String, Long> rfDateMap = rfRepository.findAll().stream()
            .collect(Collectors.groupingBy(
                rf -> rf.getInstallationDate().toString(),
                Collectors.counting()
            ));
        
        Map<String, Long> rfidDateMap = rfidRepository.findAll().stream()
            .collect(Collectors.groupingBy(
                rfid -> rfid.getInstallationDate().toString(),
                Collectors.counting()
            ));

        Set<String> allDates = new HashSet<>();
        allDates.addAll(rfDateMap.keySet());
        allDates.addAll(rfidDateMap.keySet());

        List<DashboardStatsResponse.DateCount> dateCounts = allDates.stream()
            .sorted()
            .map(date -> {
                DashboardStatsResponse.DateCount dateCount = new DashboardStatsResponse.DateCount();
                dateCount.setDate(date);
                dateCount.setRfCount(rfDateMap.getOrDefault(date, 0L));
                dateCount.setRfidCount(rfidDateMap.getOrDefault(date, 0L));
                return dateCount;
            })
            .collect(Collectors.toList());
        
        response.setDateCounts(dateCounts);

        return response;
    }

    public DashboardStatsResponse getStatsByDate(LocalDate date) {
        DashboardStatsResponse response = new DashboardStatsResponse();

        // 지역별 개수 (전체)
        List<DashboardStatsResponse.LocationCount> locationCounts = new ArrayList<>();
        List<String> locations = Arrays.asList("울산", "대구", "광주", "서울");
        
        for (String locationName : locations) {
            DashboardStatsResponse.LocationCount count = new DashboardStatsResponse.LocationCount();
            count.setLocation(locationName);
            
            Long rfCount = rfRepository.findAll().stream()
                .filter(rf -> rf.getLocation().getName().equals(locationName) 
                    && rf.getInstallationDate().equals(date))
                .count();
            Long rfidCount = rfidRepository.findAll().stream()
                .filter(rfid -> rfid.getLocation().getName().equals(locationName)
                    && rfid.getInstallationDate().equals(date))
                .count();
            
            count.setRfCount(rfCount);
            count.setRfidCount(rfidCount);
            locationCounts.add(count);
        }
        response.setLocationCounts(locationCounts);

        // 멤버십별 가격
        List<DashboardStatsResponse.PriceInfo> prices = new ArrayList<>();
        List<String> membershipGrades = Arrays.asList("BASIC", "PREMIUM", "VIP");
        
        for (String grade : membershipGrades) {
            DashboardStatsResponse.PriceInfo priceInfo = new DashboardStatsResponse.PriceInfo();
            priceInfo.setMembershipGrade(grade);
            
            priceRepository.findByMembershipGradeAndDeviceType(grade, "RF")
                .ifPresent(p -> priceInfo.setRfPrice(p.getPrice()));
            priceRepository.findByMembershipGradeAndDeviceType(grade, "RFID")
                .ifPresent(p -> priceInfo.setRfidPrice(p.getPrice()));
            
            prices.add(priceInfo);
        }
        response.setPrices(prices);

        // 특정 날짜의 개수
        long rfCount = rfRepository.countByInstallationDate(date);
        long rfidCount = rfidRepository.countByInstallationDate(date);
        
        DashboardStatsResponse.DateCount dateCount = new DashboardStatsResponse.DateCount();
        dateCount.setDate(date.toString());
        dateCount.setRfCount(rfCount);
        dateCount.setRfidCount(rfidCount);
        
        response.setDateCounts(Arrays.asList(dateCount));

        return response;
    }
}
