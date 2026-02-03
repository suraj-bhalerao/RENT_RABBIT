package com.rentrabbit.controller;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.rentrabbit.model.Car;
import com.rentrabbit.serviceImpl.CarServiceImpl;

@WebMvcTest(CarController.class)
class CarControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private CarServiceImpl carService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testGetAllCars() throws Exception {
        // Given
        Car car1 = new Car(1L, "Model S", "Tesla", 2022, true);
        Car car2 = new Car(2L, "Civic", "Honda", 2021, false);
        List<Car> cars = Arrays.asList(car1, car2);

        when(carService.getAllCars()).thenReturn(cars);

        // When & Then
        mockMvc.perform(get("/cars"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].model").value("Model S"))
                .andExpect(jsonPath("$[1].model").value("Civic"));
    }

    @Test
    void testGetCarById() throws Exception {
        // Given
        Car car = new Car(1L, "Model S", "Tesla", 2022, true);
        when(carService.getCarById(1L)).thenReturn(car);

        // When & Then
        mockMvc.perform(get("/cars/1"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.model").value("Model S"))
                .andExpect(jsonPath("$.make").value("Tesla"));
    }

    @Test
    void testGetCarByIdNotFound() throws Exception {
        // Given
        when(carService.getCarById(1L)).thenReturn(null);

        // When & Then
        mockMvc.perform(get("/cars/1"))
                .andExpect(status().isNotFound());
    }

    @Test
    void testCreateCar() throws Exception {
        // Given
        Car car = new Car(null, "Model 3", "Tesla", 2023, true);
        Car createdCar = new Car(1L, "Model 3", "Tesla", 2023, true);

        when(carService.createCar(car)).thenReturn(createdCar);

        // When & Then
        mockMvc.perform(post("/cars")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(car)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.model").value("Model 3"));
    }

    @Test
    void testUpdateCar() throws Exception {
        // Given
        Car updatedCar = new Car(1L, "Model 3", "Tesla", 2023, false);
        when(carService.updateCar(1L, updatedCar)).thenReturn(updatedCar);

        // When & Then
        mockMvc.perform(put("/cars/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(updatedCar)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.available").value(false));
    }

    @Test
    void testDeleteCar() throws Exception {
        // When & Then
        mockMvc.perform(delete("/cars/1"))
                .andExpect(status().isNoContent());
    }
}