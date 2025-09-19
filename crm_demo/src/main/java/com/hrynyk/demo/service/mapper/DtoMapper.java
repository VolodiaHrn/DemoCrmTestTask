package com.hrynyk.demo.service.mapper;

import com.hrynyk.demo.entity.Client;
import com.hrynyk.demo.entity.Contact;
import com.hrynyk.demo.entity.Task;
import com.hrynyk.demo.pojo.ClientDTO;
import com.hrynyk.demo.pojo.ContactDTO;
import com.hrynyk.demo.pojo.TaskDTO;

public class DtoMapper {

    public static ClientDTO clientToDto(Client client) {
        return new ClientDTO(client.getId(), client.getCompanyName(),
                client.getIndustryName(), client.getAddress());
    }

    public static Client dtoToClient(ClientDTO client) {
        return new Client(
                client.getId(),
                client.getCompanyName(),
                client.getIndustryName(),
                client.getAddress()
        );
    }

    public static ContactDTO contactToDto(Contact contact) {
        return new ContactDTO(contact.getId(),
                contact.getFirstName(),
                contact.getLastName(),
                contact.getEmail(),
                contact.getPhone(),
                clientToDto(contact.getClient())
        );
    }

    public static Contact dtoToContact(ContactDTO contact) {
        return new Contact(contact.getId(),
                contact.getFirstName(),
                contact.getLastName(),
                contact.getEmail(),
                contact.getPhone(),
                dtoToClient(contact.getClient())
        );
    }

    public static TaskDTO taskToDto(Task task) {
        return new TaskDTO(task.getId(),
                task.getDescription(),
                task.getStatus(),
                task.getStartDate(),
                task.getEndDate(),
                contactToDto(task.getContact())
        );
    }

    public static Task dtoToTask(TaskDTO task) {
        return new Task(task.getId(),
                task.getDescription(),
                task.getStatus(),
                task.getStartDate(),
                task.getEndDate(),
                dtoToContact(task.getContact())
        );
    }
}
