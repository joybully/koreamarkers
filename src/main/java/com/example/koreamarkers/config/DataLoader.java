package com.example.koreamarkers.config;

import com.example.koreamarkers.entity.*;
import com.example.koreamarkers.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

@Component
public class DataLoader implements CommandLineRunner {
    private final LocationRepository locationRepository;
    private final PriceRepository priceRepository;
    private final RFRepository rfRepository;
    private final RFIDRepository rfidRepository;

    @Autowired
    public DataLoader(LocationRepository locationRepository, 
                     PriceRepository priceRepository,
                     RFRepository rfRepository,
                     RFIDRepository rfidRepository) {
        this.locationRepository = locationRepository;
        this.priceRepository = priceRepository;
        this.rfRepository = rfRepository;
        this.rfidRepository = rfidRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        // Location 데이터 초기화
        if (locationRepository.count() == 0) {
            List<String> locationNames = Arrays.asList("울산", "대구", "광주", "서울");
            for (String name : locationNames) {
                Location location = new Location();
                location.setName(name);
                locationRepository.save(location);
            }
        }

        // Price 데이터 초기화
        if (priceRepository.count() == 0) {
            List<String> membershipGrades = Arrays.asList("BASIC", "PREMIUM", "VIP");
            List<String> deviceTypes = Arrays.asList("RF", "RFID");
            
            // BASIC: RF=10000, RFID=15000
            // PREMIUM: RF=8000, RFID=12000
            // VIP: RF=5000, RFID=10000
            int[][] prices = {
                {10000, 15000}, // BASIC
                {8000, 12000},  // PREMIUM
                {5000, 10000}   // VIP
            };
            
            for (int i = 0; i < membershipGrades.size(); i++) {
                for (int j = 0; j < deviceTypes.size(); j++) {
                    Price price = new Price();
                    price.setMembershipGrade(membershipGrades.get(i));
                    price.setDeviceType(deviceTypes.get(j));
                    price.setPrice(prices[i][j]);
                    priceRepository.save(price);
                }
            }
        }

        // RF 더미 데이터 생성
        if (rfRepository.count() == 0) {
            List<Location> locations = locationRepository.findAll();
            Random random = new Random();
            LocalDate startDate = LocalDate.of(2020, 1, 1);
            LocalDate endDate = LocalDate.now();
            
            String[] addresses = {
                "울산광역시 남구 삼산동", "울산광역시 북구 화봉동", "울산광역시 중구 성안동",
                "대구광역시 중구 동성로", "대구광역시 수성구 범어동", "대구광역시 달서구 성서동",
                "광주광역시 동구 충장로", "광주광역시 서구 치평동", "광주광역시 남구 봉선동",
                "서울특별시 강남구 역삼동", "서울특별시 서초구 반포동", "서울특별시 송파구 잠실동"
            };
            
            for (int i = 1; i <= 50; i++) {
                RF rf = new RF();
                rf.setUniqueId("RF-" + String.format("%04d", i));
                
                Location location = locations.get(random.nextInt(locations.size()));
                rf.setLocation(location);
                
                // 지역에 맞는 주소 선택
                int addressIndex = random.nextInt(3) + (locations.indexOf(location) * 3);
                rf.setAddress(addresses[addressIndex]);
                
                // 랜덤 매립 날짜
                long daysBetween = java.time.temporal.ChronoUnit.DAYS.between(startDate, endDate);
                LocalDate randomDate = startDate.plusDays(random.nextInt((int) daysBetween));
                rf.setInstallationDate(randomDate);
                
                rfRepository.save(rf);
            }
        }

        // RFID 더미 데이터 생성
        if (rfidRepository.count() == 0) {
            List<Location> locations = locationRepository.findAll();
            Random random = new Random();
            LocalDate startDate = LocalDate.of(2020, 1, 1);
            LocalDate endDate = LocalDate.now();
            
            String[] addresses = {
                "울산광역시 남구 삼산동", "울산광역시 북구 화봉동", "울산광역시 중구 성안동",
                "대구광역시 중구 동성로", "대구광역시 수성구 범어동", "대구광역시 달서구 성서동",
                "광주광역시 동구 충장로", "광주광역시 서구 치평동", "광주광역시 남구 봉선동",
                "서울특별시 강남구 역삼동", "서울특별시 서초구 반포동", "서울특별시 송파구 잠실동"
            };
            
            for (int i = 1; i <= 50; i++) {
                RFID rfid = new RFID();
                rfid.setUniqueId("RFID-" + String.format("%04d", i));
                
                Location location = locations.get(random.nextInt(locations.size()));
                rfid.setLocation(location);
                
                // 지역에 맞는 주소 선택
                int addressIndex = random.nextInt(3) + (locations.indexOf(location) * 3);
                rfid.setAddress(addresses[addressIndex]);
                
                // 랜덤 매립 날짜
                long daysBetween = java.time.temporal.ChronoUnit.DAYS.between(startDate, endDate);
                LocalDate randomDate = startDate.plusDays(random.nextInt((int) daysBetween));
                rfid.setInstallationDate(randomDate);
                
                rfidRepository.save(rfid);
            }
        }
    }
}
