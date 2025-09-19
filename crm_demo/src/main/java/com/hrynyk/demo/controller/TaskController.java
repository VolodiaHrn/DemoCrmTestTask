package com.hrynyk.demo.controller;

import com.hrynyk.demo.pojo.TaskDTO;
import com.hrynyk.demo.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.NoSuchElementException;

/**
 * REST controller for managing tasks.
 * Provides endpoints for retrieving, creating, and updating tasks.
 */
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api")
public class TaskController {

    @Autowired
    private TaskService taskService;

    /**
     * Retrieves a task by its ID.
     *
     * @param id the ID of the task to retrieve
     * @return ResponseEntity containing the TaskDTO if found, or HTTP 404 if not found
     * @throws NoSuchElementException if the task with the specified ID does not exist
     */
    @GetMapping("/task/{id}")
    public ResponseEntity<TaskDTO> findById(@PathVariable("id") Long id) {
        try {
            return new ResponseEntity<>(taskService.findById(id), HttpStatus.OK);
        } catch (NoSuchElementException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    /**
     * Retrieves a list of tasks associated with a contact ID.
     * If no contact ID is provided, retrieves all tasks.
     *
     * @param contactId the ID of the contact to filter tasks (optional, defaults to 0)
     * @return ResponseEntity containing a list of TaskDTOs, or HTTP 404 if no tasks are found
     * @throws NoSuchElementException if no tasks are found for the given contact ID
     */
    @GetMapping("/tasks")
    public ResponseEntity<List<TaskDTO>> findByContactId(@RequestParam(value = "contactId", defaultValue = "0", required = false) Long contactId) {
        try {
            return new ResponseEntity<>(taskService.find(contactId), HttpStatus.OK);
        } catch (NoSuchElementException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    /**
     * Updates an existing task.
     *
     * @param task the TaskDTO containing updated task information
     * @return ResponseEntity containing the updated TaskDTO, or HTTP 204 if the task cannot be updated
     * @throws NoSuchElementException if the task to update does not exist
     */
    @PutMapping("/task")
    public ResponseEntity<TaskDTO> updateContact(@RequestBody TaskDTO task) {
        try {
            return new ResponseEntity<>(taskService.updateTask(task), HttpStatus.OK);
        } catch (NoSuchElementException e) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
    }

    /**
     * Creates a new task.
     *
     * @param task the TaskDTO containing the task information to create
     * @return ResponseEntity containing the created TaskDTO with HTTP 201, or HTTP 204 if creation fails
     * @throws NoSuchElementException if the task cannot be created
     */
    @PostMapping("/task")
    public ResponseEntity<TaskDTO> createTask(@RequestBody TaskDTO task) {
        try {
            return new ResponseEntity<>(taskService.createTask(task), HttpStatus.CREATED);
        } catch (NoSuchElementException e) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
    }
}