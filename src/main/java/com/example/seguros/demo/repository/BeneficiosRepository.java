package com.example.seguros.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.seguros.demo.entity.BeneficiosEntity;

@Repository
public interface BeneficiosRepository extends JpaRepository<BeneficiosEntity, Integer>{

	@Query("SELECT be FROM BeneficiosEntity be WHERE be.seguro.idSeguro=  :idSeguroSend")
	List<BeneficiosEntity> findByIdSeguro(@Param("idSeguroSend") Integer id);

}
