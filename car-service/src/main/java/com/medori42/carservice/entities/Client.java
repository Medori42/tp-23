package com.medori42.carservice.entities;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Model class representing a Client received from the Client Service.
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Client {

    /**
     * Unique identifier for the client.
     */
    private Long id;

    /**
     * Name of the client.
     */
    private String name;

    /**
     * Age of the client.
     */
    private Integer age;
}