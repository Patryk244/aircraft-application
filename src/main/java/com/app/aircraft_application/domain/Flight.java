package com.app.aircraft_application.domain;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "flights")
public class Flight {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long flightId;

    @Column(name = "departureTime")
    private LocalDateTime departureTime;

    @Column(name = "arrivalTime")
    private LocalDateTime arrivalTime;

    @ManyToOne(fetch = FetchType.EAGER)
    private CityName departureCity;

    @ManyToOne(fetch = FetchType.EAGER)
    private CityName arrivalCity;
}