package smartdustbinforHackathon.demo.DeviceCreate.Entity;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface BinRepository extends JpaRepository<BinData, Long> {
    Optional<BinData> findByDeviceId(String deviceId);
}
