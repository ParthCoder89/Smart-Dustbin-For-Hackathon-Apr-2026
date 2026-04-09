package smartdustbinforHackathon.demo.DeviceCreate.Service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import smartdustbinforHackathon.demo.DeviceCreate.Dto.BinDto;
import smartdustbinforHackathon.demo.DeviceCreate.Entity.BinData;
import smartdustbinforHackathon.demo.DeviceCreate.Entity.BinRepository;
import smartdustbinforHackathon.demo.DeviceCreate.Mapper.BinMapper;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class BinServiceImpl implements BinService{

    private final BinRepository binRepository;

    @Override
    public BinDto addDevice(BinDto binDto) {

        BinData data = BinMapper.dtoToEntity(binDto);
        BinData saveData = binRepository.save(data);
        return BinMapper.entityToDto(saveData);
    }

    @Override
    public BinDto findDevice(String deviceId) {
        BinData saveData = binRepository.findByDeviceId(deviceId).orElseThrow(()-> new RuntimeException("Device Not Found"));
        return BinMapper.entityToDto(saveData);
    }

    @Override
    public BinDto updateDevice(BinDto binDto, String deviceId) {
        BinData saveData = binRepository.findByDeviceId(deviceId).orElse(null);
        if(saveData != null){
            saveData.setAddress(binDto.getAddress());
            saveData.setLng(binDto.getLng());
            saveData.setLat(binDto.getLat());
            saveData.setBatteryLevel(binDto.getBatteryLevel());
            saveData.setDryLevel(binDto.getDryLevel());
            saveData.setWetLevel(binDto.getWetLevel());
            saveData.setMetalLevel(binDto.getMetalLevel());
            saveData.setPlasticLevel(binDto.getPlasticLevel());

            saveData.setLastUpdated(LocalDateTime.now());
        }
        return BinMapper.entityToDto(binRepository.save(saveData));
    }

    @Override
    public void deleteDevice(String deviceId) {
        BinData saveData = binRepository.findByDeviceId(deviceId).orElseThrow(()-> new RuntimeException(("Device Not Found")));
        binRepository.delete(saveData);
    }
}