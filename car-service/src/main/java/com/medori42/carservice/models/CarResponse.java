package com.medori42.carservice.models;

import com.medori42.carservice.entities.Client;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Data Transfer Object for car information including client details.
 */
@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CarResponse {

    /**
     * Unique identifier for the car.
     */
    private Long id;

    /**
     * Brand of the car.
     */
    private String brand;

    /**
     * Model of the car.
     */
    private String model;

    /**
     * License plate number of the car.
     */
    private String licensePlate;

    /**
     * Client who owns the car.
     */
    private Client client;
}