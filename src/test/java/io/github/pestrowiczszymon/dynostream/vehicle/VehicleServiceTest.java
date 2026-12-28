package io.github.pestrowiczszymon.dynostream.vehicle;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class VehicleServiceTest {
    private final VehicleRepository repository = mock(VehicleRepository.class);
    private final VehicleService service = new VehicleService(repository);

    @Test
    void createsVehicle() {
        when(repository.save(any(Vehicle.class))).thenAnswer(call -> call.getArgument(0));

        VehicleResponse response = service.create(new CreateVehicleRequest(
                1500,
                "Sample",
                "Car",
                2020,
                "Some information",
                150,
                250));

        assertThat(response.massKg()).isEqualTo(1500);
        assertThat(response.make()).isEqualTo("Sample");
        assertThat(response.model()).isEqualTo("Car");
        assertThat(response.productionYear()).isEqualTo(2020);
        assertThat(response.info()).isEqualTo("Some information");
        assertThat(response.declaredPowerHp()).isEqualTo(150);
        assertThat(response.declaredTorqueNm()).isEqualTo(250);
    }

    @Test
    void returnsAllVehicles() {
        Vehicle first = new Vehicle(1500);
        Vehicle second = new Vehicle(2000);

        when(repository.findAll()).thenReturn(List.of(first, second));

        List<VehicleResponse> result = service.findAll();

        assertThat(result)
                .extracting(VehicleResponse::massKg)
                .containsExactly(1500, 2000);
    }

    @Test
    void returnsEmptyListWhenNoVehicles() {
        List<VehicleResponse> result = service.findAll();
        assertThat(result).isEmpty();
    }
}
