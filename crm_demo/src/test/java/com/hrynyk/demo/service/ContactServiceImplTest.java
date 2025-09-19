package com.hrynyk.demo.service;

import com.hrynyk.demo.dao.ContactRepository;
import com.hrynyk.demo.entity.Client;
import com.hrynyk.demo.entity.Contact;
import com.hrynyk.demo.pojo.ContactDTO;
import com.hrynyk.demo.service.mapper.DtoMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import static com.hrynyk.demo.service.mapper.DtoMapper.contactToDto;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * Unit tests for {@link ContactServiceImpl}.
 * <p>
 * This class tests the functionality of the {@link ContactServiceImpl} class, ensuring that
 * methods such as finding contacts by email, ID, or client, as well as creating and updating contacts,
 * behave as expected under various conditions.
 */
@ExtendWith(MockitoExtension.class)
class ContactServiceImplTest {

    @Mock
    private ContactRepository contactRepository;

    @InjectMocks
    private ContactServiceImpl contactService;

    private Contact contact;
    private ContactDTO contactDTO;
    private Client client;

    /**
     * Sets up test data before each test method.
     * <p>
     * Initializes a {@link Client}, {@link Contact}, and {@link ContactDTO} with sample data
     * to be used across test cases.
     */
    @BeforeEach
    void setUp() {
        client = new Client();
        client.setId(1L);

        contact = new Contact();
        contact.setId(1L);
        contact.setEmail("test@example.com");
        contact.setPhone("1234567890");
        contact.setFirstName("John");
        contact.setLastName("Doe");
        contact.setClient(client);

        contactDTO = new ContactDTO();
        contactDTO.setId(1L);
        contactDTO.setEmail("test@example.com");
        contactDTO.setPhone("1234567890");
        contactDTO.setFirstName("John");
        contactDTO.setLastName("Doe");
        contactDTO.setClient(DtoMapper.clientToDto(client));
    }

    /**
     * Tests the {@link ContactServiceImpl#findByEmail(String)} method when a contact exists.
     * <p>
     * Verifies that the method returns a valid {@link ContactDTO} with the expected email and first name
     * when a contact with the given email exists in the repository.
     */
    @Test
    void findByEmail_shouldReturnContactDTO_whenContactExists() {
        when(contactRepository.findByEmail("test@example.com")).thenReturn(contact);

        ContactDTO result = contactService.findByEmail("test@example.com");

        assertNotNull(result);
        assertEquals(contactDTO.getEmail(), result.getEmail());
        assertEquals(contactDTO.getFirstName(), result.getFirstName());
        verify(contactRepository, times(1)).findByEmail("test@example.com");
    }

    /**
     * Tests the {@link ContactServiceImpl#findByEmail(String)} method when a contact does not exist.
     * <p>
     * Verifies that the method returns null when no contact with the given email is found in the repository.
     */
    @Test
    void findByEmail_shouldReturnNull_whenContactDoesNotExist() {
        try (var mockedStatic = mockStatic(DtoMapper.class)) {
            mockedStatic.when(() -> contactToDto(contact)).thenReturn(contactDTO);
            when(contactRepository.findByEmail("nonexistent@example.com")).thenReturn(null);

            ContactDTO result = contactService.findByEmail("nonexistent@example.com");

            assertNull(result);
            verify(contactRepository, times(1)).findByEmail("nonexistent@example.com");
        }
    }

    /**
     * Tests the {@link ContactServiceImpl#findById(Long)} method when a contact exists.
     * <p>
     * Verifies that the method returns a valid {@link ContactDTO} with the expected ID and email
     * when a contact with the given ID exists in the repository.
     */
    @Test
    void findById_shouldReturnContactDTO_whenContactExists() {
        when(contactRepository.findById(1L)).thenReturn(Optional.of(contact));

        ContactDTO result = contactService.findById(1L);

        assertNotNull(result);
        assertEquals(contactDTO.getId(), result.getId());
        assertEquals(contactDTO.getEmail(), result.getEmail());
        verify(contactRepository, times(1)).findById(1L);
    }

    /**
     * Tests the {@link ContactServiceImpl#findById(Long)} method when a contact does not exist.
     * <p>
     * Verifies that the method throws a {@link NoSuchElementException} when no contact with
     * the given ID is found in the repository.
     */
    @Test
    void findById_shouldThrowNoSuchElementException_whenContactDoesNotExist() {
        when(contactRepository.findById(2L)).thenReturn(Optional.empty());

        assertThrows(NoSuchElementException.class, () -> contactService.findById(2L));
        verify(contactRepository, times(1)).findById(2L);
    }

    /**
     * Tests the {@link ContactServiceImpl#findByClient(Long)} method when contacts exist.
     * <p>
     * Verifies that the method returns a list of {@link ContactDTO} objects with the expected data
     * when contacts associated with the given client ID exist in the repository.
     */
    @Test
    void findByClient_shouldReturnContactDTOList_whenContactsExist() {
        List<Contact> contacts = Arrays.asList(contact);
        when(contactRepository.findByClientId(1L)).thenReturn(contacts);

        List<ContactDTO> result = contactService.findByClient(1L);

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(contactDTO.getEmail(), result.get(0).getEmail());
        verify(contactRepository, times(1)).findByClientId(1L);
    }

    /**
     * Tests the {@link ContactServiceImpl#updateContact(ContactDTO)} method when a contact exists.
     * <p>
     * Verifies that the method updates and returns a valid {@link ContactDTO} with the expected data
     * when a contact with the given ID exists in the repository.
     */
    @Test
    void updateContact_shouldUpdateAndReturnContactDTO_whenContactExists() {
        when(contactRepository.findById(1L)).thenReturn(Optional.of(contact));
        when(contactRepository.save(any(Contact.class))).thenReturn(contact);

        ContactDTO result = contactService.updateContact(contactDTO);

        assertNotNull(result);
        assertEquals(contactDTO.getEmail(), result.getEmail());
        assertEquals(contactDTO.getFirstName(), result.getFirstName());
        verify(contactRepository, times(1)).findById(1L);
        verify(contactRepository, times(1)).save(any(Contact.class));
    }

    /**
     * Tests the {@link ContactServiceImpl#updateContact(ContactDTO)} method when a contact does not exist.
     * <p>
     * Verifies that the method throws a {@link NoSuchElementException} when no contact with
     * the given ID is found in the repository.
     */
    @Test
    void updateContact_shouldThrowNoSuchElementException_whenContactDoesNotExist() {
        when(contactRepository.findById(any())).thenReturn(Optional.empty());

        assertThrows(NoSuchElementException.class, () -> contactService.updateContact(contactDTO));
        verify(contactRepository, times(1)).findById(any());
        verify(contactRepository, never()).save(any(Contact.class));
    }

    /**
     * Tests the {@link ContactServiceImpl#createContact(ContactDTO)} method.
     * <p>
     * Verifies that the method creates and returns a valid {@link ContactDTO} with the expected data
     * when a new contact is saved to the repository.
     */
    @Test
    void createContact_shouldCreateAndReturnContactDTO() {
        when(contactRepository.save(any(Contact.class))).thenReturn(contact);

        ContactDTO result = contactService.createContact(contactDTO);

        assertNotNull(result);
        assertEquals(contactDTO.getEmail(), result.getEmail());
        assertEquals(contactDTO.getFirstName(), result.getFirstName());
        verify(contactRepository, times(1)).save(any(Contact.class));
    }
}