package com.hrynyk.demo.dao;

import com.hrynyk.demo.entity.Task;
import com.hrynyk.demo.entity.TaskStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {
    @Query(value = "SELECT * FROM tasks where contact_id =?1", nativeQuery = true)
    List<Task> findByContactId(Long contactId); // Fetch tasks for a contact

    @Query(value = "SELECT * FROM tasks", nativeQuery = true)
    List<Task> findAll();
}
