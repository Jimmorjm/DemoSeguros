package com.example.seguros.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.seguros.demo.entity.GenerosEntity;

@Repository
public interface GenerosRepository extends JpaRepository<GenerosEntity, Integer>{

}
