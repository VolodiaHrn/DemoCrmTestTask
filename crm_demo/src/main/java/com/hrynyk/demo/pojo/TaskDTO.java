package com.hrynyk.demo.pojo;

import com.hrynyk.demo.entity.TaskStatus;
import jakarta.persistence.*;

import java.sql.Date;

public class TaskDTO {
    private Long id;
    private String description;
    private TaskStatus status;
    private Date startDate;
    private Date endDate;
    private ContactDTO contact;

    public TaskDTO() {
    }

    public TaskDTO(Long id, String description, TaskStatus status, Date startDate, Date endDate, ContactDTO contact) {
        this.id = id;
        this.description = description;
        this.status = status;
        this.startDate = startDate;
        this.endDate = endDate;
        this.contact = contact;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public void setStatus(TaskStatus status) {
        this.status = status;
    }

    public Date getStartDate() {
        return startDate;
    }

    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    public Date getEndDate() {
        return endDate;
    }

    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }

    public ContactDTO getContact() {
        return contact;
    }

    public void setContact(ContactDTO contact) {
        this.contact = contact;
    }
}
