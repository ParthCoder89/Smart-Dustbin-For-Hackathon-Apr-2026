package smartdustbinforHackathon.demo.DeviceCreate.Mapper;

import smartdustbinforHackathon.demo.DeviceCreate.Dto.BinDto;
import smartdustbinforHackathon.demo.DeviceCreate.Entity.BinData;

public class BinMapper {

    public static BinData dtoToEntity(BinDto binDto){

        BinData binData = new BinData();

        binData.setDeviceId(binDto.getDeviceId());
        binData.setLat(binDto.getLat());
        binData.setLng(binDto.getLng());
        binData.setAddress(binDto.getAddress());
        binData.setBatteryLevel(binDto.getBatteryLevel());
        binData.setDryLevel(binDto.getDryLevel());
        binData.setMetalLevel(binDto.getMetalLevel());
        binData.setWetLevel(binDto.getWetLevel());
        binData.setPlasticLevel(binDto.getPlasticLevel());

        return binData;
    }

    public static BinDto entityToDto(BinData binData){

        BinDto binDto = new BinDto();

        binDto.setDeviceId(binData.getDeviceId());
        binDto.setLng(binData.getLng());
        binDto.setLat(binData.getLat());
        binDto.setAddress(binData.getAddress());
        binDto.setBatteryLevel(binData.getBatteryLevel());
        binDto.setDryLevel(binData.getDryLevel());
        binDto.setMetalLevel(binData.getMetalLevel());
        binDto.setWetLevel(binData.getWetLevel());
        binDto.setPlasticLevel(binData.getPlasticLevel());

        return binDto;
    }

}
