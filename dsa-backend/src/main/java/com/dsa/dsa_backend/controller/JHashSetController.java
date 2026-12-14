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
import com.dsa.dsa_backend.model.JHashSetOperation;
import com.dsa.dsa_backend.model.StepRecorder;
import com.dsa.dsa_backend.repository.JHashSetRepository;
import com.dsa.dsa_backend.service.TracedJHashSetService;

@RestController
@RequestMapping("/api/hashset")
public class JHashSetController {

    private final JHashSetRepository repository;
    private final StepRecorder recorder;
    private final TracedJHashSetService hashSetService;

    public JHashSetController(JHashSetRepository repository) {
        this.repository = repository;
        this.recorder = new StepRecorder();
        this.hashSetService = new TracedJHashSetService(repository, recorder);
    }

    @PostMapping("/overwriteOperations")
    public boolean overwriteOperations(@RequestBody ExecutionRequest<JHashSetOperation> request) {
        if(!hashSetService.deleteAllOperations())
            return false;

        for(JHashSetOperation op : request.getOperations()) {
            hashSetService.saveOperation(op);
        }
        return true;
    }

    @GetMapping("/getAllOperations")
    public List<JHashSetOperation> getAllOperations() {
        return hashSetService.getAllOperations();
    }

    @PostMapping("/execute") // POST localhost:8080/api/hashset/execute
    public ExecutionResponse execute(@RequestBody ExecutionRequest<JHashSetOperation> request) {

        for(JHashSetOperation op : request.getOperations()) {
            try{
                switch (op.getName()) {
                    case "insert" -> {

                        if(!hashSetService.insert((int) op.getArguments().get(0)))
                        {
                            throw new IllegalCallerException("steps not recorded.!");
                        }
                    }


                    case "delete" -> {

                        if(!hashSetService.delete((int) op.getArguments().get(0)))
                        {
                            throw new IllegalCallerException("steps not recorded.!");
                        }

                    }

                    case "search" -> {

                        if(!hashSetService.search((int) op.getArguments().get(0)))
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
