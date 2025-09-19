package com.hrynyk.demo.service;

import com.hrynyk.demo.dao.ClientRepository;
import com.hrynyk.demo.dao.TaskRepository;
import com.hrynyk.demo.entity.Client;
import com.hrynyk.demo.entity.Contact;
import com.hrynyk.demo.entity.Task;
import com.hrynyk.demo.pojo.ClientDTO;
import com.hrynyk.demo.pojo.ContactDTO;
import com.hrynyk.demo.pojo.TaskDTO;
import com.hrynyk.demo.service.mapper.DtoMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.sql.Date;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import static com.hrynyk.demo.entity.TaskStatus.IN_PROGRESS;
import static com.hrynyk.demo.service.mapper.DtoMapper.taskToDto;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import static org.mockito.Mockito.times;

/**
 * Unit tests for {@link TaskServiceImpl}.
 * <p>
 * This class tests the business logic of the {@link TaskServiceImpl} class, which handles operations
 * for managing clients, including finding, creating, and updating task records. The tests use Mockito
 * to mock the {@link TaskRepository} and the static {@link DtoMapper#taskToDto} method to isolate
 * the service layer logic. Test cases cover both successful scenarios and error conditions, such as
 * non-existent clients.
 * </p>
 */
@ExtendWith(MockitoExtension.class)
class TaskServiceImplTest {

    @Mock
    private TaskRepository taskRepository;

    @InjectMocks
    private TaskServiceImpl taskService;

    private Task task;
    private TaskDTO taskDTO;
    private Contact contact;
    private ContactDTO contactDTO;

    /**
     * Sets up test data before each test method.
     * <p>
     * Initializes a sample {@link Task} and {@link TaskDTO} and other classes which could be invoked {@link ContactDTO} and {@link Contact}
     * object with test data for use in test cases.
     * </p>
     */
    @BeforeEach
    void setUp() {
        task = new Task();
        task.setId(1L);
        task.setDescription("Test Description");
        task.setStatus(IN_PROGRESS);
        task.setStartDate(Date.valueOf(LocalDate.now()));
        task.setEndDate(Date.valueOf(LocalDate.now()));

        taskDTO = new TaskDTO();
        taskDTO.setId(1L);
        taskDTO.setDescription("Test Description");
        taskDTO.setStatus(IN_PROGRESS);
        taskDTO.setStartDate(Date.valueOf(LocalDate.now()));
        taskDTO.setEndDate(Date.valueOf(LocalDate.now()));

        contactDTO = new ContactDTO();
        contactDTO.setId(1L);
        contactDTO.setFirstName("Test firstname");
        contactDTO.setLastName("Test lastname");
        contactDTO.setEmail("test@test.com");
        contactDTO.setPhone("0000000000");

        taskDTO.setContact(contactDTO);

        contact = new Contact();
        contact.setId(1L);
        contact.setFirstName("Test firstname");
        contact.setLastName("Test lastname");
        contact.setEmail("test@test.com");
        contact.setPhone("0000000000");
        task.setContact(contact);
    }


    /**
     * Tests the successful retrieval of a task by ID.
     * <p>
     * Verifies that {@link TaskServiceImpl#findById(Long)} returns the correct {@link TaskDTO}
     * when a task with the specified ID exists. Mocks the repository to return a task and checks
     * the result's properties.
     * </p>
     */
    @Test
    void testFindById_Success() {
        try (var mockedStatic = mockStatic(DtoMapper.class)) {
            mockedStatic.when(() -> taskToDto(task)).thenReturn(taskDTO);
            when(taskRepository.findById(1L)).thenReturn(Optional.of(task));

            TaskDTO result = taskService.findById(1L);

            assertNotNull(result);
            assertEquals(1L, result.getId());
            assertEquals("Test Description", result.getDescription());
            verify(taskRepository, times(1)).findById(1L);
            mockedStatic.verify(() -> taskToDto(task), times(1));
        }
    }

    /**
     * Tests the behavior when a task is not found by ID.
     * <p>
     * Verifies that {@link TaskServiceImpl#findById(Long)} throws a {@link NoSuchElementException}
     * when no task exists with the specified ID.
     * </p>
     */
    @Test
    void testFindById_NotFound_ThrowsException() {
        when(taskRepository.findById(1L)).thenReturn(Optional.empty());

        NoSuchElementException exception = assertThrows(NoSuchElementException.class, () -> taskService.findById(1L));
        assertEquals("Task with such id not exist", exception.getMessage());
        verify(taskRepository, times(1)).findById(1L);
    }

    /**
     * Tests the successful retrieval of clients depends on input parameter.
     * <p>
     * Verifies that {@link TaskServiceImpl#find(Long)} ()} returns a list of {@link TaskDTO} objects depends on input parameter
     * when clients exist in the repository. Mocks the repository to return a list containing a single client
     * and checks that the result contains the expected client data.
     * </p>
     */
    @Test
    void testFind_Success() {
        try (var mockedStatic = mockStatic(DtoMapper.class)) {
            mockedStatic.when(() -> taskToDto(task)).thenReturn(taskDTO);
            when(taskRepository.findByContactId(1L)).thenReturn(Arrays.asList(task));

            List<TaskDTO> result1 = taskService.find(1L);
            assertNotNull(result1);
            assertTrue(!result1.isEmpty());
            verify(taskRepository, times(1)).findByContactId(1L);

            when(taskRepository.findAll()).thenReturn(Arrays.asList(task));
            List<TaskDTO> result2 = taskService.find(0L);

            assertNotNull(result2);
            assertTrue(!result2.isEmpty());

            verify(taskRepository, times(1)).findAll();
        }
    }

    /**
     * Tests the retrieval of an empty task list.
     * <p>
     * Verifies that {@link TaskServiceImpl#find(Long)} returns an empty list when no tasks
     * exist in the repository.
     * </p>
     */
    @Test
    void testFind_EmptyList() {
        when(taskRepository.findAll()).thenReturn(Arrays.asList());

        List<TaskDTO> result1 = taskService.find(0l);

        assertNotNull(result1);
        assertTrue(result1.isEmpty());
        verify(taskRepository, times(1)).findAll();

        when(taskRepository.findByContactId(1l)).thenReturn(Arrays.asList());

        List<TaskDTO> result2 = taskService.find(1l);

        assertNotNull(result2);
        assertTrue(result2.isEmpty());
        verify(taskRepository, times(1)).findByContactId(1l);
    }

    /**
     * Tests the successful update of an existing task.
     * <p>
     * Verifies that {@link TaskServiceImpl#updateTask(TaskDTO)} updates an existing task and
     * returns the updated {@link TaskDTO}. Mocks the repository find and save operations and checks
     * the result's properties.
     * </p>
     */
    @Test
    void updateTask_Success() {
        try (var mockedStatic = mockStatic(DtoMapper.class)) {
            mockedStatic.when(() -> taskToDto(task)).thenReturn(taskDTO);
            when(taskRepository.findById(any())).thenReturn(Optional.of(task));
            when(taskRepository.save(any(Task.class))).thenReturn(task);

            TaskDTO result = taskService.updateTask(taskDTO);

            assertNotNull(result);
            assertEquals("Test Description", result.getDescription());
            assertEquals(IN_PROGRESS, result.getStatus());
            verify(taskRepository, times(1)).findById(any());
            verify(taskRepository, times(1)).save(any(Task.class));
            mockedStatic.verify(() -> taskToDto(task), times(1));
        }
    }

    /**
     * Tests the behavior when updating a non-existent task.
     * <p>
     * Verifies that {@link TaskServiceImpl#updateTask(TaskDTO)} throws a {@link NoSuchElementException}
     * when no task exists with the specified ID.
     * </p>
     */
    @Test
    void updateTask_NotFound_ThrowsException() {
        when(taskRepository.findById(1L)).thenReturn(Optional.empty());

        NoSuchElementException exception = assertThrows(NoSuchElementException.class,
                () -> taskService.updateTask(taskDTO));
        assertEquals("Task with such id not exist", exception.getMessage());
        verify(taskRepository, times(1)).findById(1L);
        verify(taskRepository, never()).save(any(Task.class));
    }

    /**
     * Tests the successful creation of a task.
     * <p>
     * Verifies that {@link TaskServiceImpl#createTask(TaskDTO)} creates a new task and returns
     * the corresponding {@link TaskDTO}. Mocks the repository save operation and checks the result's
     * properties.
     * </p>
     */
    @Test
    void createTask_Success() {
        try (var mockedStatic = mockStatic(DtoMapper.class)) {
            mockedStatic.when(() -> taskToDto(task)).thenReturn(taskDTO);
            when(taskRepository.save(any(Task.class))).thenReturn(task);

            TaskDTO result = taskService.createTask(taskDTO);

            assertNotNull(result);
            assertEquals("Test Description", result.getDescription());
            assertEquals(IN_PROGRESS, result.getStatus());
            verify(taskRepository, times(1)).save(any(Task.class));
            mockedStatic.verify(() -> taskToDto(task), times(1));
        }
    }
}