package com.medori42.carservice.repositories;

import com.medori42.carservice.entities.Car;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository interface for Car entity operations.
 */
@Repository
public interface CarRepository extends JpaRepository<Car, Long> {
}