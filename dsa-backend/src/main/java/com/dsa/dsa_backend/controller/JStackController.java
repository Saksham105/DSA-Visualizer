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
import com.dsa.dsa_backend.model.JStackOperation;
import com.dsa.dsa_backend.model.StepRecorder;
import com.dsa.dsa_backend.repository.JStackRepository;
import com.dsa.dsa_backend.service.TracedJStackService;


@RestController
@RequestMapping("/api/stack")
public class JStackController {

    private final JStackRepository repository;
    private final StepRecorder recorder;
    private final TracedJStackService stackService;

    public JStackController(JStackRepository repository) {
        this.repository = repository;
        this.recorder = new StepRecorder();
        this.stackService = new TracedJStackService(repository, recorder);
    }

    @PostMapping("/overwriteOperations")
    public boolean overwriteOperations(@RequestBody ExecutionRequest<JStackOperation> request) {
        if(!stackService.deleteAllOperations())
            return false;

        for(JStackOperation op : request.getOperations()) {
            stackService.saveOperation(op);
        }
        return true;
    }

    @GetMapping("/getAllOperations")
    public List<JStackOperation> getAllOperations() {
        return stackService.getAllOperations();
    }

    @PostMapping("/execute") // POST localhost:8080/api/stack/execute
    public ExecutionResponse execute(@RequestBody ExecutionRequest<JStackOperation> request) {

        for(JStackOperation op : request.getOperations()) {
            try{
                switch (op.getName()) {
                    case "push" -> {
                        
                        if(!stackService.push((int) op.getArguments().get(0)))
                        {
                            throw new IllegalCallerException("steps not recorded.!");
                        }
                    }

        
                    case "pop" -> {

                        if(!stackService.pop())
                        {
                            throw new IllegalCallerException("steps not recorded.!");
                        }

                    }

                    case "peek" -> {

                        if(!stackService.peek())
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