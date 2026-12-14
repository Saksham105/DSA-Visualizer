package com.dsa.dsa_backend.dto;

import java.util.List;

import com.dsa.dsa_backend.model.Operation;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;

public class ExecutionRequest<T extends Operation> {

    @NotEmpty(message = "At least one operation is required")
    @Valid
    private List<T> operations;

    public ExecutionRequest() {}

    public ExecutionRequest(List<T> operations) {
        this.operations = operations;
    }

    public List<T> getOperations() {
        return operations;
    }

    public void setOperations(List<T> operations) {
        this.operations = operations;
    }
}