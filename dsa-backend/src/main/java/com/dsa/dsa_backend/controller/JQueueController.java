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
import com.dsa.dsa_backend.model.JQueueOperation;
import com.dsa.dsa_backend.model.StepRecorder;
import com.dsa.dsa_backend.repository.JQueueRepository;
import com.dsa.dsa_backend.service.TracedJQueueService;


@RestController
@RequestMapping("/api/queue")
public class JQueueController {

    private final JQueueRepository repository;
    private final StepRecorder recorder;
    private final TracedJQueueService queueService;

    public JQueueController(JQueueRepository repository) {
        this.repository = repository;
        this. recorder = new StepRecorder();
        this.queueService = new TracedJQueueService(repository, recorder);
    }

    @PostMapping("/overwriteOperations")
    public boolean overwriteOperations(@RequestBody ExecutionRequest<JQueueOperation> request) {
        if(!queueService.deleteAllOperations())
            return false;

        for(JQueueOperation op : request.getOperations()) {
            queueService.saveOperation(op);
        }
        return true;
    }

    @GetMapping("/getAllOperations")
    public List<JQueueOperation> getAllOperations() {
        return queueService.getAllOperations();
    }

    @PostMapping("/execute") // POST localhost:8080/api/queue/execute
    public ExecutionResponse execute(@RequestBody ExecutionRequest<JQueueOperation> request) {

        for(JQueueOperation op : request.getOperations()) {
            try{
                switch (op.getName()) {
                    case "enqueue" -> {
                        
                        if(!queueService.enqueue((int) op.getArguments().get(0)))
                        {
                            throw new IllegalCallerException("steps not recorded.!");
                        }
                    }

        
                    case "dequeue" -> {

                        if(!queueService.dequeue())
                        {
                            throw new IllegalCallerException("steps not recorded.!");
                        }

                    }


                    case "peek" -> {

                        if(!queueService.peek())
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