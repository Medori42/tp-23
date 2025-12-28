package com.medori42.clientservice;

import com.medori42.clientservice.entities.Client;
import com.medori42.clientservice.repositories.ClientRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.annotation.Bean;

/**
 * Main application class for the Client Microservice.
 */
@SpringBootApplication
@EnableDiscoveryClient
public class ClientApplication {

    /**
     * Main method to start the Spring Boot application.
     *
     * @param args command line arguments
     */
    public static void main(String[] args) {
        SpringApplication.run(ClientApplication.class, args);
    }

    /**
     * Seeds the database with initial client data on startup.
     *
     * @param clientRepository the repository used to save clients
     * @return a CommandLineRunner bean
     */
    @Bean
    CommandLineRunner commandLineRunner(ClientRepository clientRepository) {
        return args -> {
            clientRepository.save(new Client(null, "Medori42", 21.0f));
            clientRepository.save(new Client(null, "John Doe", 30.0f));
            clientRepository.save(new Client(null, "Jane Smith", 25.0f));
            clientRepository.findAll().forEach(client -> {
                System.out.println("Client seeded: " + client.getName());
            });
        };
    }
}
