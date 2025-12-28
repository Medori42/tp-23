package com.medori42.carservice.services;

import com.medori42.carservice.entities.Car;
import com.medori42.carservice.entities.Client;
import com.medori42.carservice.models.CarResponse;
import com.medori42.carservice.repositories.CarRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;

/**
 * Service class for managing car operations and client integration.
 */
@Service
public class CarService {

    private final CarRepository carRepository;
    private final RestTemplate restTemplate;

    // Hardcoded URL for client service integration
    private static final String CLIENT_SERVICE_URL = "http://localhost:8888/SERVICE-CLIENT";

    /**
     * Constructor for CarService.
     *
     * @param carRepository the repository for car data
     * @param restTemplate  the template for REST calls
     */
    @Autowired
    public CarService(CarRepository carRepository, RestTemplate restTemplate) {
        this.carRepository = carRepository;
        this.restTemplate = restTemplate;
    }

    /**
     * Retrieves all cars and maps them to CarResponse with client details.
     *
     * @return a list of CarResponse objects
     */
    public List<CarResponse> findAll() {
        List<Car> cars = carRepository.findAll();
        ResponseEntity<Client[]> response = restTemplate.getForEntity(CLIENT_SERVICE_URL + "/api/client",
                Client[].class);
        Client[] clients = response.getBody();
        return cars.stream().map((Car car) -> mapToCarResponse(car, clients)).toList();
    }

    /**
     * Maps a Car entity to a CarResponse using the provided client list.
     *
     * @param car     the car entity
     * @param clients the array of available clients
     * @return a CarResponse object
     */
    private CarResponse mapToCarResponse(Car car, Client[] clients) {
        Client foundClient = (clients == null) ? null
                : Arrays.stream(clients)
                        .filter(client -> client.getId().equals(car.getClientId()))
                        .findFirst()
                        .orElse(null);

        return CarResponse.builder()
                .id(car.getId())
                .brand(car.getBrand())
                .client(foundClient)
                .licensePlate(car.getLicensePlate())
                .model(car.getModel())
                .build();
    }

    /**
     * Retrieves a car by its unique ID and fetches details of the owner client.
     *
     * @param carId the unique identifier of the car
     * @return a CarResponse object
     * @throws Exception if the car is not found
     */
    public CarResponse findById(Long carId) throws Exception {
        Car car = carRepository.findById(carId).orElseThrow(() -> new Exception("Invalid Car Id: " + carId));
        Client client = restTemplate.getForObject(CLIENT_SERVICE_URL + "/api/client/" + car.getClientId(),
                Client.class);
        return CarResponse.builder()
                .id(car.getId())
                .brand(car.getBrand())
                .client(client)
                .licensePlate(car.getLicensePlate())
                .model(car.getModel())
                .build();
    }
}
