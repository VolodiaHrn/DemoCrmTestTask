package com.hrynyk.demo.service;

import com.hrynyk.demo.dao.ContactRepository;
import com.hrynyk.demo.entity.Contact;
import com.hrynyk.demo.pojo.ContactDTO;
import com.hrynyk.demo.service.mapper.DtoMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

import static com.hrynyk.demo.service.mapper.DtoMapper.contactToDto;
import static com.hrynyk.demo.service.mapper.DtoMapper.dtoToClient;

/**
 * Service implementation for managing contact-related operations.
 * Handles retrieval, creation, and updating of contacts.
 */
@Service
public class ContactServiceImpl implements ContactService {

    @Autowired
    private ContactRepository contactRepository;

    /**
     * Retrieves a contact by its email address.
     *
     * @param email the email address of the contact to retrieve
     * @return the ContactDTO representing the contact
     * @throws NoSuchElementException if the contact with the specified email does not exist
     */
    @Override
    public ContactDTO findByEmail(String email) {
        return contactToDto(contactRepository.findByEmail(email));
    }

    /**
     * Retrieves a contact by its ID.
     *
     * @param id the ID of the contact to retrieve
     * @return the ContactDTO representing the contact
     * @throws NoSuchElementException if the contact with the specified ID does not exist
     */
    @Override
    public ContactDTO findById(Long id) {
        Contact contact = contactRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Contact with such id not exist"));
        return contactToDto(contact);
    }

    /**
     * Retrieves a list of contacts associated with a client ID.
     *
     * @param clientId the ID of the client to filter contacts
     * @return a list of ContactDTO objects representing the contacts
     */
    @Override
    public List<ContactDTO> findByClient(Long clientId) {
        return contactRepository.findByClientId(clientId)
                .stream().map(DtoMapper::contactToDto).collect(Collectors.toList());
    }

    /**
     * Updates an existing contact with the provided information.
     *
     * @param contact the ContactDTO containing updated contact information
     * @return the updated ContactDTO
     * @throws NoSuchElementException if the contact with the specified ID does not exist
     */
    @Override
    public ContactDTO updateContact(ContactDTO contact) {
        Contact existingClient = contactRepository.findById(contact.getId())
                .orElseThrow(() -> new NoSuchElementException("Contact with such id not exist"));
        existingClient.setClient(dtoToClient(contact.getClient()));
        existingClient.setEmail(contact.getEmail());
        existingClient.setPhone(contact.getPhone());
        existingClient.setFirstName(contact.getFirstName());
        existingClient.setLastName(contact.getLastName());
        Contact result = contactRepository.save(existingClient);
        return contactToDto(result);
    }

    /**
     * Creates a new contact with the provided information.
     *
     * @param contact the ContactDTO containing the contact information to create
     * @return the created ContactDTO
     */
    @Override
    public ContactDTO createContact(ContactDTO contact) {
        Contact newContact = new Contact();
        newContact.setClient(dtoToClient(contact.getClient()));
        newContact.setEmail(contact.getEmail());
        newContact.setPhone(contact.getPhone());
        newContact.setFirstName(contact.getFirstName());
        newContact.setLastName(contact.getLastName());
        Contact result = contactRepository.save(newContact);
        return contactToDto(result);
    }
}