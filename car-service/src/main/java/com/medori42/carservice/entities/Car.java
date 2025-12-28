package com.medori42.carservice.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Entity representing a car in the system.
 */
@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Car {

    /**
     * Unique identifier for the car.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Brand or manufacturer of the car.
     */
    private String brand;

    /**
     * Model name of the car.
     */
    private String model;

    /**
     * License plate number of the car.
     */
    private String licensePlate;

    /**
     * ID of the owner client.
     */
    private Long clientId;
}