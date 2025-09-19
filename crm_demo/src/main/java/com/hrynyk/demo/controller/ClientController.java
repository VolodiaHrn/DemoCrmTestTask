package com.hrynyk.demo.controller;

import com.hrynyk.demo.pojo.ClientDTO;
import com.hrynyk.demo.service.ClientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.NoSuchElementException;

/**
 * REST controller for managing clients.
 * Provides endpoints for retrieving, creating, and updating clients.
 */
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api")
public class ClientController {

    @Autowired
    private ClientService clientService;

    /**
     * Retrieves a client by its ID.
     *
     * @param id the ID of the client to retrieve
     * @return ResponseEntity containing the ClientDTO if found, or HTTP 404 if not found
     * @throws NoSuchElementException if the client with the specified ID does not exist
     */
    @GetMapping("/client/{id}")
    public ResponseEntity<ClientDTO> findById(@PathVariable("id") Long id) {
        try {
            return new ResponseEntity<>(clientService.findById(id), HttpStatus.OK);
        } catch (NoSuchElementException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    /**
     * Retrieves a list of all clients.
     *
     * @return ResponseEntity containing a list of ClientDTOs, or HTTP 204 if no clients are found
     * @throws NoSuchElementException if no clients are found
     */
    @GetMapping("/clients")
    public ResponseEntity<List<ClientDTO>> findAll() {
        try {
            return new ResponseEntity<>(clientService.finAllClients(), HttpStatus.OK);
        } catch (NoSuchElementException e) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
    }

    /**
     * Updates an existing client.
     *
     * @param client the ClientDTO containing updated client information
     * @return ResponseEntity containing the updated ClientDTO, or HTTP 204 if the client cannot be updated
     * @throws NoSuchElementException if the client to update does not exist
     */
    @PutMapping("/client")
    public ResponseEntity<ClientDTO> updateClient(@RequestBody ClientDTO client) {
        try {
            return new ResponseEntity<>(clientService.updateClient(client), HttpStatus.OK);
        } catch (NoSuchElementException e) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
    }

    /**
     * Creates a new client.
     *
     * @param client the ClientDTO containing the client information to create
     * @return ResponseEntity containing the created ClientDTO with HTTP 201, or HTTP 204 if creation fails
     * @throws NoSuchElementException if the client cannot be created
     */
    @PostMapping("/client")
    public ResponseEntity<ClientDTO> createClient(@RequestBody ClientDTO client) {
        try {
            return new ResponseEntity<>(clientService.updateClient(client), HttpStatus.CREATED);
        } catch (NoSuchElementException e) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
    }
}