package com.dsa.dsa_backend.model;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "queue_table")
public class JQueueOperation extends Operation {
    public JQueueOperation() {
        super();
    }

    public JQueueOperation(String name, List<Object> arguments) {
        super(name, arguments);
    }
}
