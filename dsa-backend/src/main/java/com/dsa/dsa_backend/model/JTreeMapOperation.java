package com.dsa.dsa_backend.model;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "treemap_table")
public class JTreeMapOperation extends Operation {
    public JTreeMapOperation() {
        super();
    }

    public JTreeMapOperation(String name, List<Object> arguments) {
        super(name, arguments);
    }
}
