package com.company.cars.controller;

import com.company.cars.dto.CarRequestDTO;
import com.company.cars.dto.CarResponseDTO;
import com.company.cars.service.CarService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(CarController.class)
class CarControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private CarService carService;

    @Test
    void createCar_shouldReturnCreatedCar() throws Exception {
        CarRequestDTO requestDTO = new CarRequestDTO("Toyota", "Corolla", 2020);
        CarResponseDTO responseDTO = new CarResponseDTO(1L, "Toyota", "Corolla", 2020);

        when(carService.createCar(any(CarRequestDTO.class))).thenReturn(responseDTO);

        mockMvc.perform(post("/api/v1/cars")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(requestDTO)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(responseDTO.id()))
                .andExpect(jsonPath("$.brand").value(responseDTO.brand()))
                .andExpect(jsonPath("$.model").value(responseDTO.model()))
                .andExpect(jsonPath("$.year").value(responseDTO.year()));
    }

    @Test
    void updateCar_shouldReturnUpdatedCar() throws Exception {
        Long carId = 1L;
        CarRequestDTO requestDTO = new CarRequestDTO("Toyota", "Corolla", 2021);
        CarResponseDTO responseDTO = new CarResponseDTO(carId, "Toyota", "Corolla", 2021);

        when(carService.updateCar(any(Long.class), any(CarRequestDTO.class))).thenReturn(responseDTO);

        mockMvc.perform(put("/api/v1/cars/{id}", carId)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(requestDTO)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(responseDTO.id()))
                .andExpect(jsonPath("$.brand").value(responseDTO.brand()))
                .andExpect(jsonPath("$.model").value(responseDTO.model()))
                .andExpect(jsonPath("$.year").value(responseDTO.year()));
    }

    @Test
    void getAllCars_shouldReturnListOfCars() throws Exception {
        CarResponseDTO responseDTO1 = new CarResponseDTO(1L, "Toyota", "Corolla", 2020);
        CarResponseDTO responseDTO2 = new CarResponseDTO(2L, "Honda", "Civic", 2019);

        when(carService.getAllCars()).thenReturn(List.of(responseDTO1, responseDTO2));

        mockMvc.perform(get("/api/v1/cars")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(responseDTO1.id()))
                .andExpect(jsonPath("$[0].brand").value(responseDTO1.brand()))
                .andExpect(jsonPath("$[0].model").value(responseDTO1.model()))
                .andExpect(jsonPath("$[0].year").value(responseDTO1.year()))
                .andExpect(jsonPath("$[1].id").value(responseDTO2.id()))
                .andExpect(jsonPath("$[1].brand").value(responseDTO2.brand()))
                .andExpect(jsonPath("$[1].model").value(responseDTO2.model()))
                .andExpect(jsonPath("$[1].year").value(responseDTO2.year()));
    }
}
