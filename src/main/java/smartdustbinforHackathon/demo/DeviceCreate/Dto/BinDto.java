package smartdustbinforHackathon.demo.DeviceCreate.Dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class BinDto {

    String deviceId;
    String address;
    Integer batteryLevel;
    Integer dryLevel;
    Integer wetLevel;
    Integer metalLevel;
    Integer plasticLevel;
}
