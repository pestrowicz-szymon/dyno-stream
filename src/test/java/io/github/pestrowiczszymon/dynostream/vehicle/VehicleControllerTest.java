package io.github.pestrowiczszymon.dynostream.vehicle;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(VehicleController.class)
class VehicleControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private VehicleService service;

    @Test
    void createsVehicle() throws Exception {
        when(service.create(any())).thenReturn(new VehicleResponse(
                1L,
                "Make",
                "Model",
                2020,
                "Some info",
                1500,
                150,
                250));

        mockMvc.perform(post("/api/vehicles")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"make": "Make", "model": "Model", "productionYear": 2020, "info": "Some info", "massKg": 1500, "declaredPowerHp": 150, "declaredTorqueNm": 250}
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.make").value("Make"))
                .andExpect(jsonPath("$.model").value("Model"))
                .andExpect(jsonPath("$.productionYear").value(2020))
                .andExpect(jsonPath("$.info").value("Some info"))
                .andExpect(jsonPath("$.massKg").value(1500))
                .andExpect(jsonPath("$.declaredPowerHp").value(150))
                .andExpect(jsonPath("$.declaredTorqueNm").value(250));
    }

    @Test
    void returnsAllVehicles() throws Exception {
        when(service.findAll()).thenReturn(List.of(
                new VehicleResponse(
                    1L,
                    "Make",
                    "Model",
                    2020,
                    "Some info",
                    1500,
                    150,
                    250),
                new VehicleResponse(
                        2L,
                        "Sample",
                        "Car",
                        2010,
                        "Additional data",
                        2000,
                        120,
                        350)));

        mockMvc.perform(get("/api/vehicles"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2));
    }

    @Test
    void returnsEmptyListWhenNoVehicles() throws Exception {
        when(service.findAll()).thenReturn(List.of());

        mockMvc.perform(get("/api/vehicles"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(0));
    }

    @Test
    void rejectsNegativeMass() throws Exception {
        mockMvc.perform(post("/api/vehicles")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"make": "Make", "model": "Model", "productionYear": 2020, "info": "Some info", "massKg": -5, "declaredPowerHp": 150, "declaredTorqueNm": 250}
                                """))
                .andExpect(status().isBadRequest());

        verify(service, never()).create(any());
    }

    @Test
    void rejectsEmptyMass() throws Exception {
        mockMvc.perform(post("/api/vehicles")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"make": "Make", "model": "Model", "productionYear": 2020, "info": "Some info", "declaredPowerHp": 150, "declaredTorqueNm": 250}
                                """))
                .andExpect(status().isBadRequest());

        verify(service, never()).create(any());
    }

    @Test
    void rejectsMakeLengthZero() throws Exception {
        mockMvc.perform(post("/api/vehicles")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"make": "", "model": "Model", "productionYear": 2020, "info": "Some info", "massKg": 1500, "declaredPowerHp": 150, "declaredTorqueNm": 250}
                                """))
                .andExpect(status().isBadRequest());

        verify(service, never()).create(any());
    }

    @Test
    void rejectsWrongProductionYear() throws Exception {
        mockMvc.perform(post("/api/vehicles")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"make": "Make", "model": "Model", "productionYear": 1800, "info": "Some info", "massKg": 1500, "declaredPowerHp": 150, "declaredTorqueNm": 250}
                                """))
                .andExpect(status().isBadRequest());

        verify(service, never()).create(any());
    }

    @Test
    void acceptsMinimumYear() throws Exception {
        mockMvc.perform(post("/api/vehicles")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"make": "Make", "model": "Model", "productionYear": 1801, "info": "Some info", "massKg": 1500, "declaredPowerHp": 150, "declaredTorqueNm": 250}
                                """))
                .andExpect(status().isCreated());

        verify(service).create(any());
    }

    @Test
    void findsVehicleById() throws Exception {
        when(service.findById(1L)).thenReturn(new VehicleResponse(
                1L,
                "Make",
                "Model",
                2020,
                "Some info",
                1500,
                150,
                250));

        mockMvc.perform(get("/api/vehicles/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.make").value("Make"))
                .andExpect(jsonPath("$.model").value("Model"))
                .andExpect(jsonPath("$.productionYear").value(2020))
                .andExpect(jsonPath("$.info").value("Some info"))
                .andExpect(jsonPath("$.massKg").value(1500))
                .andExpect(jsonPath("$.declaredPowerHp").value(150))
                .andExpect(jsonPath("$.declaredTorqueNm").value(250));
    }

    @Test
    void returnsNotFoundWhenVehicleDoesNotExist() throws Exception {
        when(service.findById(99L)).thenThrow(new VehicleNotFoundException(99L));

        mockMvc.perform(get("/api/vehicles/99"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.detail").value("Vehicle 99 not found"));
    }

    @Test
    void returnsBadRequestWhenIdIsNotNumber() throws Exception {
        mockMvc.perform(get("/api/vehicles/abc"))
                .andExpect(status().isBadRequest());

        verify(service, never()).findById(any());
    }

    @Test
    void updatesVehicle() throws Exception {
        VehicleResponse response = new VehicleResponse(
                1L,
                "Make",
                "Model",
                2020,
                "Some info",
                1500,
                150,
                250);

        when(service.update(eq(1L), any())).thenReturn(response);

        mockMvc.perform(put("/api/vehicles/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"make": "Make", "model": "Model", "productionYear": 2020, "info": "Some info", "massKg": 1500, "declaredPowerHp": 150, "declaredTorqueNm": 250}
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.make").value("Make"))
                .andExpect(jsonPath("$.model").value("Model"))
                .andExpect(jsonPath("$.productionYear").value(2020))
                .andExpect(jsonPath("$.info").value("Some info"))
                .andExpect(jsonPath("$.massKg").value(1500))
                .andExpect(jsonPath("$.declaredPowerHp").value(150))
                .andExpect(jsonPath("$.declaredTorqueNm").value(250));
    }

    @Test
    void returnsBadRequestWhenUpdatingNegativeMass() throws Exception {
        mockMvc.perform(put("/api/vehicles/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                                {"make": "Make", "model": "Model", "productionYear": 2020, "info": "Some info", "massKg": -5, "declaredPowerHp": 150, "declaredTorqueNm": 250}
                                """))
                .andExpect(status().isBadRequest());

        verify(service, never()).update(any(), any());
    }

    @Test
    void returnsNotFoundWhenUpdateNonExistingVehicle() throws Exception {
        when(service.update(eq(99L), any())).thenThrow(new VehicleNotFoundException(99L));

        mockMvc.perform(put("/api/vehicles/99")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"make": "Make", "model": "Model", "productionYear": 2020, "info": "Some info", "massKg": 1500, "declaredPowerHp": 150, "declaredTorqueNm": 250}
                                """))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.detail").value("Vehicle 99 not found"));
    }

    @Test
    void deletesVehicle() throws Exception {
        mockMvc.perform(delete("/api/vehicles/1"))
                .andExpect(status().isNoContent());

        verify(service).delete(1L);
    }

    @Test
    void returnsNotFoundWhenDeleteNotExistingVehicle() throws Exception {
        doThrow(new VehicleNotFoundException(99L)).when(service).delete(99L);

        mockMvc.perform(delete("/api/vehicles/99"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.detail").value("Vehicle 99 not found"));
    }
}
