package com.example.koreamarkers.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "prices")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Price {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String membershipGrade; // BASIC, PREMIUM, VIP

    @Column(nullable = false)
    private String deviceType; // RF, RFID

    @Column(nullable = false)
    private Integer price;
}
