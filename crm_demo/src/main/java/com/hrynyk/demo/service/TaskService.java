package com.hrynyk.demo.service;

import com.hrynyk.demo.pojo.TaskDTO;

import java.util.List;

public interface TaskService {

    TaskDTO findById(Long id);

    List<TaskDTO> find(Long contactId);

    TaskDTO updateTask(TaskDTO task);

    TaskDTO createTask(TaskDTO task);

}
