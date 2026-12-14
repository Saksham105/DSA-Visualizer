package com.dsa.dsa_backend.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dsa.dsa_backend.dto.ExecutionRequest;
import com.dsa.dsa_backend.dto.ExecutionResponse;
import com.dsa.dsa_backend.model.ExecutionTrace;
import com.dsa.dsa_backend.model.JArrayListOperation;
import com.dsa.dsa_backend.model.Operation;
import com.dsa.dsa_backend.model.StepRecorder;
import com.dsa.dsa_backend.repository.JArrayListRepository;
import com.dsa.dsa_backend.service.TracedJArrayListService;

@RestController
@RequestMapping("/api/arraylist")
public class JArrayListController {

    private final JArrayListRepository repository;
    private final StepRecorder recorder;
    private final TracedJArrayListService arrayListService;

    public JArrayListController(JArrayListRepository repository) {
        this.repository = repository;
        this.recorder = new StepRecorder();
        this.arrayListService = new TracedJArrayListService(repository, recorder);
    }

    @PostMapping("/overwriteOperations") // POST localhost:8080/api/arraylist/saveOperations
    public boolean overwriteOperations(@RequestBody ExecutionRequest<JArrayListOperation> request) {
        if(!arrayListService.deleteAllOperations())
            return false;

        for(JArrayListOperation op : request.getOperations()) {
            arrayListService.saveOperation(op);
        }
        return true;
    }

    @GetMapping("/getAllOperations") // GET localhost:8080/api/arraylist/getAllOperations
    public List<JArrayListOperation> getAllOperations() {
        return arrayListService.getAllOperations();
    }

    @PostMapping("/execute") // POST localhost:8080/api/arraylist/execute
    public ExecutionResponse execute(@RequestBody ExecutionRequest<JArrayListOperation> request) {

        for(Operation op : request.getOperations()) {
            try{
                switch (op.getName()) {
                    case "add" -> {
                        
                        if(!arrayListService.add((int) op.getArguments().get(0)))
                        {
                            throw new IllegalCallerException("steps not recorded.!");
                        }
                    }

                    case "addFirst" -> {

                        if(!arrayListService.addFirst((int) op.getArguments().get(0)))
                        {
                            throw new IllegalCallerException("steps not recorded.!");
                        }

                    }

                    case "remove" -> {

                        if(!arrayListService.remove((int) op.getArguments().get(0)))
                        {
                            throw new IllegalCallerException("steps not recorded.!");
                        }

                    }

                    case "set" -> {

                        if(!arrayListService.set((int) op.getArguments().get(0), (int) op.getArguments().get(1)))
                        {
                            throw new IllegalCallerException("steps not recorded.!");
                        }

                    }

                    case "get" -> {

                        if(!arrayListService.get((int) op.getArguments().get(0)))
                        {
                            throw new IllegalCallerException("steps not recorded.!");
                        }

                    }

                    case "linearSearch" -> {

                        if(!arrayListService.linear_search((int) op.getArguments().get(0)))
                        {
                            throw new IllegalCallerException("steps not recorded.!");
                        }

                    }

                    case "binarySearch" -> {

                        if(!arrayListService.binary_search((int) op.getArguments().get(0)))
                        {
                            throw new IllegalCallerException("steps not recorded.!");
                        }

                    }

                    case "bubbleSort" -> {

                        if(!arrayListService.bubble_sort())
                        {
                            throw new IllegalCallerException("steps not recorded.!");
                        }

                    }

                    case "insertionSort" -> {

                        if(!arrayListService.insertion_sort())
                        {
                            throw new IllegalCallerException("steps not recorded.!");
                        }

                    }

                    default -> throw new IllegalArgumentException("invalid operation.!");

                }
            } catch(IllegalCallerException e )
            {
                System.out.println("ERROR: " + e);
            }
        }
        

        ExecutionTrace holder = recorder.buildTrace();
        return new ExecutionResponse(holder);
    }
}