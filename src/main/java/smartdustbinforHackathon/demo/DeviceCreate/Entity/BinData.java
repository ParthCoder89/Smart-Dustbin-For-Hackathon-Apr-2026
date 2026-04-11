package smartdustbinforHackathon.demo.DeviceCreate.Entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BinData {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    @Column(unique = true, nullable = false)
    String deviceId;
    @Column
    String address;
    @Column
    Integer batteryLevel;
    @Column(nullable = true)
    Integer dryLevel;
    @Column(nullable = true)
    Integer wetLevel;
    @Column(nullable = true)
    Integer metalLevel;
    @Column(nullable = true)
    Integer plasticLevel;
    @Column(nullable = true)
    LocalDateTime lastUpdated;
}
