package com.example.koreamarkers.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DashboardStatsResponse {
    private List<LocationCount> locationCounts;
    private List<PriceInfo> prices;
    private List<DateCount> dateCounts;
    
    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    public static class LocationCount {
        private String location;
        private Long rfCount;
        private Long rfidCount;
    }
    
    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    public static class PriceInfo {
        private String membershipGrade;
        private Integer rfPrice;
        private Integer rfidPrice;
    }
    
    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    public static class DateCount {
        private String date;
        private Long rfCount;
        private Long rfidCount;
    }
}
