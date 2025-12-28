package com.medori42.clientservice.services;

import com.medori42.clientservice.entities.Client;
import com.medori42.clientservice.repositories.ClientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service class for managing clients.
 */
@Service
public class ClientService {

    private final ClientRepository clientRepository;

    /**
     * Constructor for ClientService.
     *
     * @param clientRepository the repository used for client persistence
     */
    @Autowired
    public ClientService(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    /**
     * Finds all clients in the database.
     *
     * @return a list of all clients
     */
    public List<Client> findAll() {
        return clientRepository.findAll();
    }

    /**
     * Finds a client by their unique identifier.
     *
     * @param clientId the unique ID of the client
     * @return the found client
     * @throws Exception if the client is not found
     */
    public Client findById(Long clientId) throws Exception {
        return clientRepository.findById(clientId).orElseThrow(() -> new Exception("Invalid Client ID: " + clientId));
    }

    /**
     * Adds a new client to the database.
     *
     * @param client the client to be added
     */
    public void addClient(Client client) {
        clientRepository.save(client);
    }
}
