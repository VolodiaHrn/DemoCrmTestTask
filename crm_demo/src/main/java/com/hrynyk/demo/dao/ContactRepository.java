package com.hrynyk.demo.dao;

import com.hrynyk.demo.entity.Contact;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ContactRepository extends JpaRepository<Contact, Long> {
    @Query(value = "SELECT * FROM contacts where client_id=?1", nativeQuery = true)
    List<Contact> findByClientId(Long clientId);

    @Query(value = "SELECT * FROM contacts where email=?1", nativeQuery = true)
    Contact findByEmail(String email);
}
