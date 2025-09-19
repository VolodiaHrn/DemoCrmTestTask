package com.hrynyk.demo.service;

import com.hrynyk.demo.pojo.ContactDTO;

import java.util.List;

public interface ContactService {

    ContactDTO findByEmail(String email);

    ContactDTO findById(Long id);

    List<ContactDTO> findByClient(Long companyId);

    ContactDTO updateContact(ContactDTO client);

    ContactDTO createContact(ContactDTO client);


}
