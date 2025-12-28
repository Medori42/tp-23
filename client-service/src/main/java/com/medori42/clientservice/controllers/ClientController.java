package com.medori42.clientservice.controllers;

import com.medori42.clientservice.entities.Client;
import com.medori42.clientservice.services.ClientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller for managing client-related operations.
 */
@RestController
@RequestMapping("api/client")
public class ClientController {

    private final ClientService clientService;

    /**
     * Constructor for ClientController.
     *
     * @param clientService the service used for client operations
     */
    @Autowired
    public ClientController(ClientService clientService) {
        this.clientService = clientService;
    }

    /**
     * Retrieves all clients.
     *
     * @return a list of all clients
     */
    @GetMapping
    public List<Client> findAll() {
        return clientService.findAll();
    }

    /**
     * Retrieves a client by their unique ID.
     *
     * @param clientId the unique identifier of the client
     * @return the found client
     * @throws Exception if the client is not found
     */
    @GetMapping("/{id}")
    public Client findById(@PathVariable("id") Long clientId) throws Exception {
        return clientService.findById(clientId);
    }

    /**
     * Saves a new client.
     *
     * @param client the client object to save
     */
    @PostMapping
    public void save(@RequestBody Client client) {
        clientService.addClient(client);
    }
}