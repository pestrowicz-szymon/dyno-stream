package io.github.pestrowiczszymon.dynostream.vehicle;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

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

    @Test
    void findsVehicleById() {
        Vehicle vehicle = new Vehicle(1500);
        vehicle.setMake("Make");
        vehicle.setModel("Model");
        vehicle.setProductionYear(2020);
        vehicle.setInfo("Some info");
        vehicle.setDeclaredPowerHp(150);
        vehicle.setDeclaredTorqueNm(250);

        when(repository.findById(1L)).thenReturn(Optional.of(vehicle));

        VehicleResponse response = service.findById(1L);

        assertThat(response.massKg()).isEqualTo(1500);
        assertThat(response.make()).isEqualTo("Make");
        assertThat(response.model()).isEqualTo("Model");
        assertThat(response.productionYear()).isEqualTo(2020);
        assertThat(response.info()).isEqualTo("Some info");
        assertThat(response.declaredPowerHp()).isEqualTo(150);
        assertThat(response.declaredTorqueNm()).isEqualTo(250);
    }

    @Test
    void vehicleWithGivenIdDoesntExist() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.findById(99L))
                .isInstanceOf(VehicleNotFoundException.class)
                .hasMessageContaining("99");
    }

    @Test
    void updatesVehicle() {
        Vehicle vehicle = new Vehicle(1500);
        vehicle.setMake("Make");
        vehicle.setModel("Model");
        vehicle.setProductionYear(2020);
        vehicle.setInfo("Some info");
        vehicle.setDeclaredPowerHp(150);
        vehicle.setDeclaredTorqueNm(250);

        when(repository.findById(1L)).thenReturn(Optional.of(vehicle));

        VehicleResponse response = service.update(1L, new UpdateVehicleRequest(
                2000,
                "Sample",
                "Car",
                2010,
                null,
                120,
                300
        ));

        assertThat(response.massKg()).isEqualTo(2000);
        assertThat(response.make()).isEqualTo("Sample");
        assertThat(response.model()).isEqualTo("Car");
        assertThat(response.productionYear()).isEqualTo(2010);
        assertThat(response.info()).isNull();
        assertThat(response.declaredPowerHp()).isEqualTo(120);
        assertThat(response.declaredTorqueNm()).isEqualTo(300);
    }

    @Test
    void throwsWhenUpdatingNonExistingVehicle() {
        UpdateVehicleRequest request = new UpdateVehicleRequest(
                2000,
                "Sample",
                "Car",
                2010,
                "Additional data",
                120,
                300
        );

        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.update(99L, request))
                .isInstanceOf(VehicleNotFoundException.class)
                .hasMessageContaining("99");
    }

    @Test
    void deletesVehicle() {
        Vehicle vehicle = new Vehicle(1500);

        when(repository.findById(1L)).thenReturn(Optional.of(vehicle));

        service.delete(1L);

        verify(repository).delete(vehicle);
    }

    @Test
    void throwWhenDeletingNonExistingVehicle() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.delete(99L))
                .isInstanceOf(VehicleNotFoundException.class)
                .hasMessageContaining("99");

        verify(repository, never()).delete(any());
    }
}
