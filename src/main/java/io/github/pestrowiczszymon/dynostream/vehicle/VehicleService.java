package io.github.pestrowiczszymon.dynostream.vehicle;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class VehicleService {

    private final VehicleRepository repository;

    public VehicleService(VehicleRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public VehicleResponse create(CreateVehicleRequest request) {
        Vehicle vehicle = new Vehicle(request.massKg());
        vehicle.setMake(request.make());
        vehicle.setModel(request.model());
        vehicle.setProductionYear(request.productionYear());
        vehicle.setInfo(request.info());
        vehicle.setDeclaredPowerHp(request.declaredPowerHp());
        vehicle.setDeclaredTorqueNm(request.declaredTorqueNm());
        return VehicleResponse.from(repository.save(vehicle));
    }

    @Transactional(readOnly = true)
    public List<VehicleResponse> findAll() {
        return repository.findAll()
                .stream()
                .map(VehicleResponse::from)
                .toList();
    }

    @Transactional(readOnly = true)
    public VehicleResponse findById(Long id) {
        Vehicle vehicle = repository.findById(id)
                .orElseThrow(() -> new VehicleNotFoundException(id));
        return VehicleResponse.from(vehicle);
    }

    @Transactional
    public VehicleResponse update(Long id, UpdateVehicleRequest request) {
        Vehicle vehicle = repository.findById(id)
                .orElseThrow(() -> new VehicleNotFoundException(id));
        vehicle.setMassKg(request.massKg());
        vehicle.setMake(request.make());
        vehicle.setModel(request.model());
        vehicle.setProductionYear(request.productionYear());
        vehicle.setInfo(request.info());
        vehicle.setDeclaredPowerHp(request.declaredPowerHp());
        vehicle.setDeclaredTorqueNm(request.declaredTorqueNm());
        return VehicleResponse.from(vehicle);
    }

    @Transactional
    public void delete(Long id) {
        Vehicle vehicle = repository.findById(id)
                .orElseThrow(() -> new VehicleNotFoundException(id));

        repository.delete(vehicle);
    }
}
