package io.github.pestrowiczszymon.dynostream.vehicle;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;
import org.springframework.context.annotation.Import;
import io.github.pestrowiczszymon.dynostream.TestcontainersConfiguration;
import org.springframework.dao.DataIntegrityViolationException;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@DataJpaTest
@Import(TestcontainersConfiguration.class)
class VehicleRepositoryTest {

    @Autowired
    private VehicleRepository repository;

    @Autowired
    private TestEntityManager entityManager;

    @Test
    void saveAndReadVehicle() {
        Vehicle saved = repository.save(new Vehicle(1500));

        entityManager.flush();
        entityManager.clear();

        Vehicle found = repository.findById(saved.getId()).orElseThrow();

        assertThat(found.getMassKg()).isEqualTo(1500);
    }

    @Test
    void saveAndReadComplexVehicle() {
        Vehicle vehicle = new Vehicle(1500);
        vehicle.setMake("Make");
        vehicle.setModel("Model");
        vehicle.setProductionYear(2010);
        vehicle.setInfo("1.5l");
        vehicle.setDeclaredPowerHp(136);
        vehicle.setDeclaredTorqueNm(220);
        Vehicle saved = repository.save(vehicle);

        entityManager.flush();
        entityManager.clear();

        Vehicle found = repository.findById(saved.getId()).orElseThrow();

        assertThat(found.getMassKg()).isEqualTo(1500);
        assertThat(found.getMake()).isEqualTo("Make");
        assertThat(found.getModel()).isEqualTo("Model");
        assertThat(found.getProductionYear()).isEqualTo(2010);
        assertThat(found.getInfo()).isEqualTo("1.5l");
        assertThat(found.getDeclaredPowerHp()).isEqualTo(136);
        assertThat(found.getDeclaredTorqueNm()).isEqualTo(220);
    }

    @Test
    void rejectNegativeMass() {
        assertThatThrownBy(() -> repository.saveAndFlush(new Vehicle(-1500)))
                .isInstanceOf(DataIntegrityViolationException.class);
    }
}
