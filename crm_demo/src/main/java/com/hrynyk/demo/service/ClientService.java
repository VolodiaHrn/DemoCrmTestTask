package com.hrynyk.demo.service;

import com.hrynyk.demo.pojo.ClientDTO;

import java.util.List;

public interface ClientService {

    List<ClientDTO> finAllClients();

    ClientDTO findById(Long id);

    ClientDTO updateClient(ClientDTO client);

    ClientDTO createClient(ClientDTO client);

}
