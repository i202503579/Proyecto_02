package com.cibertec.proyectoweb.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cibertec.proyectoweb.entity.ClienteEntity;

public interface IClienteRepository extends JpaRepository<ClienteEntity, Long>{

}
