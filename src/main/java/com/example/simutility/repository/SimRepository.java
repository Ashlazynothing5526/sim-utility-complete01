package com.example.simutility.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.simutility.model.SimEntity;
public interface SimRepository extends JpaRepository<SimEntity,Long>{}