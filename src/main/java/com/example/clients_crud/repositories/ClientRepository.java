package com.example.clients_crud.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.clients_crud.entities.Client;

public interface ClientRepository extends JpaRepository<Client, Long> {

}
