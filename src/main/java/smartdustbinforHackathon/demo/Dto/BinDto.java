package smartdustbinforHackathon.demo.Dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class BinDto {

    String uniqueId;
    Double longitude;
    Double latitude;
    String address;
    Integer batteryLevel;
    Integer dryLevel;
    Integer wetLevel;
    Integer metalLevel;
    Integer plasticLevel;
}
