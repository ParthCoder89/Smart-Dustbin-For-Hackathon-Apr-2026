package smartdustbinforHackathon.demo.DeviceCreate.Service;

import smartdustbinforHackathon.demo.DeviceCreate.Dto.BinDto;

public interface BinService {
    BinDto addDevice(BinDto binDto);
    BinDto findDevice(String deviceId);
    BinDto updateDevice(BinDto binDto, String deviceId);
    void deleteDevice(String deviceId);
}
