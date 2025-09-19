package com.hrynyk.demo.service;

import com.hrynyk.demo.dao.ClientRepository;
import com.hrynyk.demo.entity.Client;
import com.hrynyk.demo.pojo.ClientDTO;
import com.hrynyk.demo.service.mapper.DtoMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

import static com.hrynyk.demo.service.mapper.DtoMapper.clientToDto;

/**
 * Service implementation for managing client-related operations.
 * Handles retrieval, creation, and updating of clients with caching support.
 */
@Service
@EnableCaching
public class ClientServiceImpl implements ClientService {

    @Autowired
    private ClientRepository clientRepository;

    /**
     * Retrieves a list of all clients from the repository.
     * Results are cached to improve performance.
     *
     * @return a list of ClientDTO objects representing all clients
     * @throws NoSuchElementException if no clients are found
     */
    @Override
    @Cacheable("clients")
    public List<ClientDTO> finAllClients() {
        return clientRepository.findAll().stream()
                .map(DtoMapper::clientToDto)
                .collect(Collectors.toList());
    }

    /**
     * Retrieves a client by its ID.
     *
     * @param id the ID of the client to retrieve
     * @return the ClientDTO representing the client
     * @throws NoSuchElementException if the client with the specified ID does not exist
     */
    @Override
    public ClientDTO findById(Long id) {
        Client client = clientRepository.findById(id).orElseThrow(() -> new NoSuchElementException("Client with such id not exist"));
        return clientToDto(client);
    }

    /**
     * Updates an existing client with the provided information.
     * Evicts the client cache to ensure data consistency.
     *
     * @param client the ClientDTO containing updated client information
     * @return the updated ClientDTO
     * @throws NoSuchElementException if the client with the specified ID does not exist
     */
    @Override
    @CacheEvict(value = "clients", allEntries = true)
    public ClientDTO updateClient(ClientDTO client) {
        Client existingClient = clientRepository.findById(client.getId())
                .orElseThrow(() -> new NoSuchElementException("Client with such id not exist"));
        existingClient.setAddress(client.getAddress());
        existingClient.setIndustryName(client.getIndustryName());
        existingClient.setCompanyName(client.getCompanyName());
        Client result = clientRepository.save(existingClient);
        return clientToDto(result);
    }

    /**
     * Creates a new client with the provided information.
     * Evicts the client cache to ensure data consistency.
     *
     * @param client the ClientDTO containing the client information to create
     * @return the created ClientDTO
     */
    @Override
    @CacheEvict(value = "clients", allEntries = true)
    public ClientDTO createClient(ClientDTO client) {
        Client newClient = new Client();
        newClient.setAddress(client.getAddress());
        newClient.setIndustryName(client.getIndustryName());
        newClient.setCompanyName(client.getCompanyName());
        Client result = clientRepository.save(newClient);
        return clientToDto(result);
    }
}