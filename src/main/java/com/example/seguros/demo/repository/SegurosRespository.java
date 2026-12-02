package com.example.seguros.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.seguros.demo.entity.SegurosEntity;

@Repository
public interface SegurosRespository extends JpaRepository<SegurosEntity, Integer>{

}
