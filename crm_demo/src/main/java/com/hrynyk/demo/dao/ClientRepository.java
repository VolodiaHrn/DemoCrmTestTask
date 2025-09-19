package com.hrynyk.demo.dao;

import com.hrynyk.demo.entity.Client;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface ClientRepository extends JpaRepository<Client, Long> {

    @Query(value = "SELECT * FROM clients", nativeQuery = true)
    List<Client> findAll();

    Page<Client> findAll(Specification spec, Pageable pageable);

    @Query(value = "SELECT * FROM clients", nativeQuery = true)
    Page<Client> findAllWithPagination(Pageable pageable);

    @Query(value = "SELECT * FROM clients r WHERE r.id = ?1", nativeQuery = true)
    Optional<Client> findById(Long id);

}
