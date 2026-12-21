package io.github.pestrowiczszymon.dynostream.vehicle;

public record VehicleResponse(Long id,
                              String make,
                              String model,
                              Integer productionYear,
                              String info,
                              Integer massKg,
                              Integer declaredPowerHp,
                              Integer declaredTorqueNm) {
    static VehicleResponse from(Vehicle vehicle) {
        return new VehicleResponse(
                vehicle.getId(),
                vehicle.getMake(),
                vehicle.getModel(),
                vehicle.getProductionYear(),
                vehicle.getInfo(),
                vehicle.getMassKg(),
                vehicle.getDeclaredPowerHp(),
                vehicle.getDeclaredTorqueNm());
    }
}
