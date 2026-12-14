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
import com.dsa.dsa_backend.model.JLinkedListOperation;
import com.dsa.dsa_backend.model.StepRecorder;
import com.dsa.dsa_backend.repository.JLinkedListRepository;
import com.dsa.dsa_backend.service.TracedJLinkedListService;


@RestController
@RequestMapping("/api/linkedlist")
public class JLinkedListController {

    private final JLinkedListRepository repository;
    private final StepRecorder recorder;
    private final TracedJLinkedListService linkedListService;

    public JLinkedListController(JLinkedListRepository repository) {
        this.repository = repository;
        this.recorder = new StepRecorder();
        this.linkedListService = new TracedJLinkedListService(repository, recorder);
    }

    @PostMapping("/overwriteOperations")
    public boolean overwriteOperations(@RequestBody ExecutionRequest<JLinkedListOperation> request) {
        if(!linkedListService.deleteAllOperations())
            return false;

        for(JLinkedListOperation op : request.getOperations()) {
            linkedListService.saveOperation(op);
        }
        return true;
    }

    @GetMapping("/getAllOperations")
    public List<JLinkedListOperation> getAllOperations() {
        return linkedListService.getAllOperations();
    }

    @PostMapping("/execute") // POST localhost:8080/api/linkedlist/execute
    public ExecutionResponse execute(@RequestBody ExecutionRequest<JLinkedListOperation> request) {

        for(JLinkedListOperation op : request.getOperations()) {
            try{
                switch (op.getName()) {
                    case "add" -> {
                        
                        if(!linkedListService.add((int) op.getArguments().get(0)))
                        {
                            throw new IllegalCallerException("steps not recorded.!");
                        }
                    }

                    case "addFirst" -> {

                        if(!linkedListService.addFirst((int) op.getArguments().get(0)))
                        {
                            throw new IllegalCallerException("steps not recorded.!");
                        }

                    }

                    case "remove" -> {

                        if(!linkedListService.remove((int) op.getArguments().get(0)))
                        {
                            throw new IllegalCallerException("steps not recorded.!");
                        }

                    }

                    case "set" -> {

                        if(!linkedListService.set((int) op.getArguments().get(0), (int) op.getArguments().get(1)))
                        {
                            throw new IllegalCallerException("steps not recorded.!");
                        }

                    }

                    case "get" -> {

                        if(!linkedListService.get((int) op.getArguments().get(0)))
                        {
                            throw new IllegalCallerException("steps not recorded.!");
                        }

                    }

                    case "linearSearch" -> {

                        if(!linkedListService.linear_search((int) op.getArguments().get(0)))
                        {
                            throw new IllegalCallerException("steps not recorded.!");
                        }

                    }

                    case "reverse" -> {

                        if(!linkedListService.reverse())
                        {
                            throw new IllegalCallerException("steps not recorded.!");
                        }

                    }


                    case "insertionSort" -> {

                        if(!linkedListService.insertion_sort())
                        {
                            throw new IllegalCallerException("steps not recorded.!");
                        }

                    }

                    case "middleNode" -> {

                        if(!linkedListService.middleNode())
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