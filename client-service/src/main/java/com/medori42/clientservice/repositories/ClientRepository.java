package com.medori42.clientservice.repositories;

import com.medori42.clientservice.entities.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository interface for Client entity operations.
 */
@Repository
public interface ClientRepository extends JpaRepository<Client, Long> {
}