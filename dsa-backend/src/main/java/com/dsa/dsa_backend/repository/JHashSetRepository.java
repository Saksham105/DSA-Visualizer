package com.dsa.dsa_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dsa.dsa_backend.model.JHashSetOperation;

@Repository
public interface JHashSetRepository extends JpaRepository<JHashSetOperation, Long> {
    
}
