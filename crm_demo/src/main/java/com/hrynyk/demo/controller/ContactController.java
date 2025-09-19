package com.hrynyk.demo.controller;

import com.hrynyk.demo.entity.Contact;
import com.hrynyk.demo.pojo.ContactDTO;
import com.hrynyk.demo.service.ContactService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.NoSuchElementException;

/**
 * REST controller for managing contacts.
 * Provides endpoints for retrieving, creating, and updating contacts.
 */
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api")
public class ContactController {

    @Autowired
    private ContactService contactService;

    /**
     * Retrieves a contact by its ID.
     *
     * @param id the ID of the contact to retrieve
     * @return ResponseEntity containing the ContactDTO if found, or HTTP 404 if not found
     * @throws NoSuchElementException if the contact with the specified ID does not exist
     */
    @GetMapping("/contact/{id}")
    public ResponseEntity<ContactDTO> findById(@PathVariable("id") Long id) {
        try {
            return new ResponseEntity<>(contactService.findById(id), HttpStatus.OK);
        } catch (NoSuchElementException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    /**
     * Retrieves a list of contacts associated with a client ID.
     *
     * @param clientId the ID of the client to filter contacts
     * @return ResponseEntity containing a list of ContactDTOs, or HTTP 404 if no contacts are found
     * @throws NoSuchElementException if no contacts are found for the given client ID
     */
    @GetMapping("/contacts")
    public ResponseEntity<List<ContactDTO>> findByClientId(@RequestParam("clientId") Long clientId) {
        try {
            return new ResponseEntity<>(contactService.findByClient(clientId), HttpStatus.OK);
        } catch (NoSuchElementException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    /**
     * Updates an existing contact.
     *
     * @param contact the ContactDTO containing updated contact information
     * @return ResponseEntity containing the updated ContactDTO, or HTTP 204 if the contact cannot be updated
     * @throws NoSuchElementException if the contact to update does not exist
     */
    @PutMapping("/contact")
    public ResponseEntity<ContactDTO> updateContact(@RequestBody ContactDTO contact) {
        try {
            return new ResponseEntity<>(contactService.updateContact(contact), HttpStatus.OK);
        } catch (NoSuchElementException e) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
    }

    /**
     * Creates a new contact.
     *
     * @param contact the ContactDTO containing the contact information to create
     * @return ResponseEntity containing the created ContactDTO with HTTP 201, or HTTP 204 if creation fails
     * @throws NoSuchElementException if the contact cannot be created
     */
    @PostMapping("/contact")
    public ResponseEntity<ContactDTO> createContact(@RequestBody ContactDTO contact) {
        try {
            return new ResponseEntity<>(contactService.updateContact(contact), HttpStatus.CREATED);
        } catch (NoSuchElementException e) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
    }
}