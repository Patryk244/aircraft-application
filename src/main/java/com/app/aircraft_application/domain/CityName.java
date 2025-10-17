package com.app.aircraft_application.domain;

import jakarta.persistence.*;
import lombok.*;

@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "cityNames", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"cityName", "postcode"})
})
public class CityName {
    @Id
    @GeneratedValue
    private Long cityId;

    @Column(name = "cityName")
    private String cityName;

    @Column(name = "postcode", unique = true)
    private String postcode;
}
