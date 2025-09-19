package com.hrynyk.demo.service;

import com.hrynyk.demo.dao.ClientRepository;
import com.hrynyk.demo.entity.Client;
import com.hrynyk.demo.pojo.ClientDTO;
import com.hrynyk.demo.service.mapper.DtoMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.*;

import static com.hrynyk.demo.service.mapper.DtoMapper.clientToDto;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Unit tests for {@link ClientServiceImpl}.
 * <p>
 * This class tests the business logic of the {@link ClientServiceImpl} class, which handles operations
 * for managing clients, including finding, creating, and updating client records. The tests use Mockito
 * to mock the {@link ClientRepository} and the static {@link DtoMapper#clientToDto} method to isolate
 * the service layer logic. Test cases cover both successful scenarios and error conditions, such as
 * non-existent clients.
 * </p>
 */
@ExtendWith(MockitoExtension.class)
class ClientServiceImplTest {

    @Mock
    private ClientRepository clientRepository;

    @InjectMocks
    private ClientServiceImpl clientService;

    private Client client;
    private ClientDTO clientDTO;

    /**
     * Sets up test data before each test method.
     * <p>
     * Initializes a sample {@link Client} and {@link ClientDTO} object with test data for use in test cases.
     * The client has ID 1, company name "Test Corp", industry name "Tech", and address "123 Test St".
     * </p>
     */
    @BeforeEach
    void setUp() {
        client = new Client();
        client.setId(1L);
        client.setCompanyName("Test Corp");
        client.setIndustryName("Tech");
        client.setAddress("123 Test St");

        clientDTO = new ClientDTO();
        clientDTO.setId(1L);
        clientDTO.setCompanyName("Test Corp");
        clientDTO.setIndustryName("Tech");
        clientDTO.setAddress("123 Test St");
    }

    /**
     * Tests the successful retrieval of all clients.
     * <p>
     * Verifies that {@link ClientServiceImpl#finAllClients()} returns a list of {@link ClientDTO} objects
     * when clients exist in the repository. Mocks the repository to return a list containing a single client
     * and checks that the result contains the expected client data.
     * </p>
     */
    @Test
    void testFindAllClients_Success() {
        try (var mockedStatic = mockStatic(DtoMapper.class)) {
            mockedStatic.when(() -> clientToDto(client)).thenReturn(clientDTO);
            when(clientRepository.findAll()).thenReturn(Arrays.asList(client));

            List<ClientDTO> result = clientService.finAllClients();

            assertNotNull(result);
            assertEquals(1, result.size());
            assertEquals("Test Corp", result.get(0).getCompanyName());
            verify(clientRepository, times(1)).findAll();
            mockedStatic.verify(() -> clientToDto(client), times(1));
        }
    }

    /**
     * Tests the retrieval of an empty client list.
     * <p>
     * Verifies that {@link ClientServiceImpl#finAllClients()} returns an empty list when no clients
     * exist in the repository.
     * </p>
     */
    @Test
    void testFindAllClients_EmptyList() {
        when(clientRepository.findAll()).thenReturn(Arrays.asList());

        List<ClientDTO> result = clientService.finAllClients();

        assertNotNull(result);
        assertTrue(result.isEmpty());
        verify(clientRepository, times(1)).findAll();
    }

    /**
     * Tests the successful retrieval of a client by ID.
     * <p>
     * Verifies that {@link ClientServiceImpl#findById(Long)} returns the correct {@link ClientDTO}
     * when a client with the specified ID exists. Mocks the repository to return a client and checks
     * the result's properties.
     * </p>
     */
    @Test
    void testFindById_Success() {
        try (var mockedStatic = mockStatic(DtoMapper.class)) {
            mockedStatic.when(() -> clientToDto(client)).thenReturn(clientDTO);
            when(clientRepository.findById(1L)).thenReturn(Optional.of(client));

            ClientDTO result = clientService.findById(1L);

            assertNotNull(result);
            assertEquals(1L, result.getId());
            assertEquals("Test Corp", result.getCompanyName());
            verify(clientRepository, times(1)).findById(1L);
            mockedStatic.verify(() -> clientToDto(client), times(1));
        }
    }

    /**
     * Tests the behavior when a client is not found by ID.
     * <p>
     * Verifies that {@link ClientServiceImpl#findById(Long)} throws a {@link NoSuchElementException}
     * when no client exists with the specified ID.
     * </p>
     */
    @Test
    void testFindById_NotFound_ThrowsException() {
        when(clientRepository.findById(1L)).thenReturn(Optional.empty());

        NoSuchElementException exception = assertThrows(NoSuchElementException.class, () -> clientService.findById(1L));
        assertEquals("Client with such id not exist", exception.getMessage());
        verify(clientRepository, times(1)).findById(1L);
    }

    /**
     * Tests the successful creation of a client.
     * <p>
     * Verifies that {@link ClientServiceImpl#createClient(ClientDTO)} creates a new client and returns
     * the corresponding {@link ClientDTO}. Mocks the repository save operation and checks the result's
     * properties.
     * </p>
     */
    @Test
    void testCreateClient_Success() {
        try (var mockedStatic = mockStatic(DtoMapper.class)) {
            mockedStatic.when(() -> clientToDto(client)).thenReturn(clientDTO);
            when(clientRepository.save(any(Client.class))).thenReturn(client);

            ClientDTO result = clientService.createClient(clientDTO);

            assertNotNull(result);
            assertEquals("Test Corp", result.getCompanyName());
            assertEquals("Tech", result.getIndustryName());
            assertEquals("123 Test St", result.getAddress());
            verify(clientRepository, times(1)).save(any(Client.class));
            mockedStatic.verify(() -> clientToDto(client), times(1));
        }
    }

    /**
     * Tests the successful update of an existing client.
     * <p>
     * Verifies that {@link ClientServiceImpl#updateClient(ClientDTO)} updates an existing client and
     * returns the updated {@link ClientDTO}. Mocks the repository find and save operations and checks
     * the result's properties.
     * </p>
     */
    @Test
    void testUpdateClient_Success() {
        try (var mockedStatic = mockStatic(DtoMapper.class)) {
            mockedStatic.when(() -> clientToDto(client)).thenReturn(clientDTO);
            when(clientRepository.findById(1L)).thenReturn(Optional.of(client));
            when(clientRepository.save(any(Client.class))).thenReturn(client);

            ClientDTO result = clientService.updateClient(clientDTO);

            assertNotNull(result);
            assertEquals("Test Corp", result.getCompanyName());
            assertEquals("Tech", result.getIndustryName());
            assertEquals("123 Test St", result.getAddress());
            verify(clientRepository, times(1)).findById(1L);
            verify(clientRepository, times(1)).save(any(Client.class));
            mockedStatic.verify(() -> clientToDto(client), times(1));
        }
    }

    /**
     * Tests the behavior when updating a non-existent client.
     * <p>
     * Verifies that {@link ClientServiceImpl#updateClient(ClientDTO)} throws a {@link NoSuchElementException}
     * when no client exists with the specified ID.
     * </p>
     */
    @Test
    void testUpdateClient_NotFound_ThrowsException() {
        when(clientRepository.findById(1L)).thenReturn(Optional.empty());

        NoSuchElementException exception = assertThrows(NoSuchElementException.class, () -> clientService.updateClient(clientDTO));
        assertEquals("Client with such id not exist", exception.getMessage());
        verify(clientRepository, times(1)).findById(1L);
        verify(clientRepository, never()).save(any(Client.class));
    }
}