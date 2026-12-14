package com.dsa.dsa_backend.model;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "hashset_table")
public class JHashSetOperation extends Operation {
    public JHashSetOperation() {
        super();
    }

    public JHashSetOperation(String name, List<Object> arguments) {
        super(name, arguments);
    }
}
