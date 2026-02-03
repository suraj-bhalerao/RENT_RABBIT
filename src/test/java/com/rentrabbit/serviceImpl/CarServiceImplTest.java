package com.rentrabbit.serviceImpl;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.rentrabbit.exceptions.CarNotFoundException;
import com.rentrabbit.model.Car;
import com.rentrabbit.repository.CarRepository;

@ExtendWith(MockitoExtension.class)
class CarServiceImplTest {

    @Mock
    private CarRepository carRepository;

    @InjectMocks
    private CarServiceImpl carService;

    @Test
    void testGetAllCars() {
        // Given
        Car car1 = new Car(1L, "Model S", "Tesla", 2022, true);
        Car car2 = new Car(2L, "Civic", "Honda", 2021, false);
        List<Car> cars = Arrays.asList(car1, car2);

        when(carRepository.findAll()).thenReturn(cars);

        // When
        List<Car> result = carService.getAllCars();

        // Then
        assertEquals(2, result.size());
        assertEquals("Model S", result.get(0).getModel());
        assertEquals("Civic", result.get(1).getModel());
        verify(carRepository, times(1)).findAll();
    }

    @Test
    void testGetCarById() {
        // Given
        Car car = new Car(1L, "Model S", "Tesla", 2022, true);
        when(carRepository.findById(1L)).thenReturn(Optional.of(car));

        // When
        Car result = carService.getCarById(1L);

        // Then
        assertNotNull(result);
        assertEquals("Model S", result.getModel());
        assertEquals("Tesla", result.getMake());
        verify(carRepository, times(1)).findById(1L);
    }

    @Test
    void testGetCarByIdNotFound() {
        // Given
        when(carRepository.findById(1L)).thenReturn(Optional.empty());

        // When & Then
        assertThrows(CarNotFoundException.class, () -> carService.getCarById(1L));
        verify(carRepository, times(1)).findById(1L);
    }

    @Test
    void testCreateCar() {
        // Given
        Car car = new Car(null, "Model 3", "Tesla", 2023, true);
        Car savedCar = new Car(1L, "Model 3", "Tesla", 2023, true);

        when(carRepository.save(car)).thenReturn(savedCar);

        // When
        Car result = carService.createCar(car);

        // Then
        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("Model 3", result.getModel());
        verify(carRepository, times(1)).save(car);
    }

    @Test
    void testUpdateCar() {
        // Given
        Car existingCar = new Car(1L, "Model S", "Tesla", 2022, true);
        Car updatedCar = new Car(1L, "Model 3", "Tesla", 2023, false);

        when(carRepository.findById(1L)).thenReturn(Optional.of(existingCar));
        when(carRepository.save(any(Car.class))).thenReturn(updatedCar);

        // When
        Car result = carService.updateCar(1L, updatedCar);

        // Then
        assertNotNull(result);
        assertEquals("Model 3", result.getModel());
        assertEquals(2023, result.getYear());
        assertFalse(result.isAvailable());
        verify(carRepository, times(1)).findById(1L);
        verify(carRepository, times(1)).save(existingCar);
    }

    @Test
    void testUpdateCarNotFound() {
        // Given
        Car updatedCar = new Car(1L, "Model 3", "Tesla", 2023, false);
        when(carRepository.findById(1L)).thenReturn(Optional.empty());

        // When
        Car result = carService.updateCar(1L, updatedCar);

        // Then
        assertNull(result);
        verify(carRepository, times(1)).findById(1L);
        verify(carRepository, never()).save(any(Car.class));
    }

    @Test
    void testDeleteCar() {
        // When
        carService.deleteCar(1L);

        // Then
        verify(carRepository, times(1)).deleteById(1L);
    }
}