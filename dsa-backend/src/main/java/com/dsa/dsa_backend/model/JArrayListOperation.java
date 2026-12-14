package com.dsa.dsa_backend.model;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "arraylist_table")
public class JArrayListOperation extends Operation {
    public JArrayListOperation() {
        super();
    }

    public JArrayListOperation(String name, List<Object> arguments) {
        super(name, arguments);
    }
}
