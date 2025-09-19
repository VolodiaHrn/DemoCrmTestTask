package com.hrynyk.demo.service;

import com.hrynyk.demo.dao.TaskRepository;
import com.hrynyk.demo.entity.Task;
import com.hrynyk.demo.pojo.TaskDTO;
import com.hrynyk.demo.service.mapper.DtoMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

import static com.hrynyk.demo.service.mapper.DtoMapper.dtoToContact;
import static com.hrynyk.demo.service.mapper.DtoMapper.taskToDto;

/**
 * Service implementation for managing task-related operations.
 * Handles retrieval, creation, and updating of tasks.
 */
@Repository
public class TaskServiceImpl implements TaskService {

    @Autowired
    private TaskRepository taskRepository;

    /**
     * Retrieves a task by its ID.
     *
     * @param id the ID of the task to retrieve
     * @return the TaskDTO representing the task
     * @throws NoSuchElementException if the task with the specified ID does not exist
     */
    @Override
    public TaskDTO findById(Long id) {
        Task task = taskRepository.findById(id).orElseThrow(() -> new NoSuchElementException("Task with such id not exist"));
        return taskToDto(task);
    }

    /**
     * Retrieves a list of tasks associated with a contact ID.
     *
     * @param contactId the ID of the contact to filter tasks
     * @return a list of TaskDTO objects representing the tasks
     */
    public List<TaskDTO> findByContactId(Long contactId) {
        return taskRepository.findByContactId(contactId).stream()
                .map(DtoMapper::taskToDto).collect(Collectors.toList());
    }

    /**
     * Retrieves tasks based on the provided contact ID.
     * If contactId is greater than 0, retrieves tasks for that contact; otherwise, retrieves all tasks.
     *
     * @param contactId the ID of the contact to filter tasks, or 0 to retrieve all tasks
     * @return a list of TaskDTO objects
     */
    @Override
    public List<TaskDTO> find(Long contactId) {
        if (contactId > 0) {
            return findByContactId(contactId);
        }
        return findAll();
    }

    /**
     * Retrieves a list of all tasks.
     *
     * @return a list of TaskDTO objects representing all tasks
     */
    public List<TaskDTO> findAll() {
        return taskRepository.findAll().stream()
                .map(DtoMapper::taskToDto).collect(Collectors.toList());
    }

    /**
     * Updates an existing task with the provided information.
     *
     * @param task the TaskDTO containing updated task information
     * @return the updated TaskDTO
     * @throws NoSuchElementException if the task with the specified ID does not exist
     */
    @Override
    public TaskDTO updateTask(TaskDTO task) {
        Task existingTask = taskRepository.findById(task.getId())
                .orElseThrow(() -> new NoSuchElementException("Task with such id not exist"));
        existingTask.setId(task.getId());
        existingTask.setDescription(task.getDescription());
        existingTask.setStatus(task.getStatus());
        existingTask.setStartDate(task.getStartDate());
        existingTask.setEndDate(task.getEndDate());
        existingTask.setContact(dtoToContact(task.getContact()));
        Task result = taskRepository.save(existingTask);
        return taskToDto(result);
    }

    /**
     * Creates a new task with the provided information.
     *
     * @param task the TaskDTO containing the task information to create
     * @return the created TaskDTO
     */
    @Override
    public TaskDTO createTask(TaskDTO task) {
        Task newTask = new Task();
        newTask.setDescription(task.getDescription());
        newTask.setStatus(task.getStatus());
        newTask.setStartDate(task.getStartDate());
        newTask.setEndDate(task.getEndDate());
        newTask.setContact(dtoToContact(task.getContact()));
        Task result = taskRepository.save(newTask);
        return taskToDto(result);
    }
}