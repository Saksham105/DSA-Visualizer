package com.dsa.dsa_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dsa.dsa_backend.model.JQueueOperation;

@Repository
public interface JQueueRepository extends JpaRepository<JQueueOperation, Long> {
    
}
