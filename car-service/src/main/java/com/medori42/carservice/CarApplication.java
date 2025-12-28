package com.medori42.carservice;

import com.medori42.carservice.entities.Car;
import com.medori42.carservice.repositories.CarRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.annotation.Bean;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.client.RestTemplate;

/**
 * Main application class for the Car Microservice.
 */
@SpringBootApplication
@EnableDiscoveryClient
public class CarApplication {

    /**
     * Main method to start the Spring Boot application.
     *
     * @param args command line arguments
     */
    public static void main(String[] args) {
        SpringApplication.run(CarApplication.class, args);
    }

    /**
     * Seeds the database with initial car data on startup.
     *
     * @param carRepository the repository used to save cars
     * @return a CommandLineRunner bean
     */
    @Bean
    CommandLineRunner commandLineRunner(CarRepository carRepository) {
        return args -> {
            carRepository.save(new Car(null, "Toyota", "Camry", "ABC-123", 1L));
            carRepository.save(new Car(null, "Honda", "Civic", "XYZ-789", 2L));
            carRepository.save(new Car(null, "Ford", "Mustang", "FAST-50", 1L));
            carRepository.findAll().forEach(car -> {
                System.out.println("Car seeded: " + car.getBrand() + " " + car.getModel());
            });
        };
    }

    /**
     * Configures a RestTemplate with connection timeouts.
     *
     * @return a RestTemplate bean
     */
    @Bean
    public RestTemplate restTemplate() {
        RestTemplate restTemplate = new RestTemplate();
        SimpleClientHttpRequestFactory requestFactory = new SimpleClientHttpRequestFactory();
        requestFactory.setConnectTimeout(5000);
        requestFactory.setReadTimeout(5000);
        restTemplate.setRequestFactory(requestFactory);

        return restTemplate;
    }
}
