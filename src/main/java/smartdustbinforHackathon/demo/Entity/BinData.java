package smartdustbinforHackathon.demo.Entity;

import jakarta.persistence.*;
import lombok.*;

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
    String uniqueId;
    @Column
    Double longitude;
    @Column
    Double latitude;
    @Column
    String address;
    @Column
    Integer batteryLevel;
    @Column
    Integer dryLevel;
    @Column
    Integer wetLevel;
    @Column
    Integer metalLevel;
    @Column
    Integer plasticLevel;
}
