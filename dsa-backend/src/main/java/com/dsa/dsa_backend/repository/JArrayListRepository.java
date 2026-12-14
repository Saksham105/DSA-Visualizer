package com.dsa.dsa_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dsa.dsa_backend.model.JArrayListOperation;

@Repository
public interface JArrayListRepository extends JpaRepository<JArrayListOperation, Long>{
    
}
