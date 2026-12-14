package com.dsa.dsa_backend.model;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "linkedlist_table")
public class JLinkedListOperation extends Operation {
    public JLinkedListOperation() {
        super();
    }

    public JLinkedListOperation(String name, List<Object> arguments) {
        super(name, arguments);
    }
}
