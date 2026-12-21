package io.github.pestrowiczszymon.dynostream.vehicle;

import jakarta.validation.constraints.*;

public record CreateVehicleRequest(
        @NotNull @Positive Integer massKg,
        @Size(min = 1, max = 100) String make,
        @Size(min = 1, max = 100) String model,
        @Min(1801) Integer productionYear,
        @Size(min = 1, max = 1000) String info,
        @Positive Integer declaredPowerHp,
        @Positive Integer declaredTorqueNm
) { }
