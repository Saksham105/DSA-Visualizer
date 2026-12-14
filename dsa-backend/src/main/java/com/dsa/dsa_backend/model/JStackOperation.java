package com.dsa.dsa_backend.model;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "stack_table")
public class JStackOperation extends Operation {
    public JStackOperation() {
        super();
    }

    public JStackOperation(String name, List<Object> arguments) {
        super(name, arguments);
    }
}
