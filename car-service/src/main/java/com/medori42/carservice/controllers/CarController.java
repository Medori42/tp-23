package com.medori42.carservice.controllers;

import com.medori42.carservice.models.CarResponse;
import com.medori42.carservice.services.CarService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Controller for managing car-related operations.
 */
@RestController
@RequestMapping("api/car")
public class CarController {

    private final CarService carService;

    /**
     * Constructor for CarController.
     *
     * @param carService the service used for car operations
     */
    @Autowired
    public CarController(CarService carService) {
        this.carService = carService;
    }

    /**
     * Retrieves all cars.
     *
     * @return a list of all car responses
     */
    @GetMapping
    public List<CarResponse> findAll() {
        return carService.findAll();
    }

    /**
     * Retrieves a car by its unique ID.
     *
     * @param carId the unique identifier of the car
     * @return the car response
     * @throws Exception if the car is not found
     */
    @GetMapping("/{id}")
    public CarResponse findById(@PathVariable("id") Long carId) throws Exception {
        return carService.findById(carId);
    }
}