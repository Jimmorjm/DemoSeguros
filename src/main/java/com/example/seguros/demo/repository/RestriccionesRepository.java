package com.example.seguros.demo.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.seguros.demo.entity.RestriccionesEntity;

@Repository
public interface RestriccionesRepository extends JpaRepository<RestriccionesEntity, Integer>{

	@Query("SELECT re FROM RestriccionesEntity re WHERE re.seguro.idSeguro = :idSeguroSend")
	Optional<RestriccionesEntity> findByIdSeguro(@Param("idSeguroSend") Integer id);

}
