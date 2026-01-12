package com.example.koreamarkers.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "rfs")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RF {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String uniqueId;

    @Column(nullable = false)
    private String address;

    @Column(nullable = false)
    private LocalDate installationDate;

    @ManyToOne
    @JoinColumn(name = "location_id", nullable = false)
    private Location location;
}
