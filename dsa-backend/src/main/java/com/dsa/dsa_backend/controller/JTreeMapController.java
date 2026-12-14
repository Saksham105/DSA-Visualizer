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
import com.dsa.dsa_backend.model.JTreeMapOperation;
import com.dsa.dsa_backend.model.StepRecorder;
import com.dsa.dsa_backend.repository.JTreeMapRepository;
import com.dsa.dsa_backend.service.TracedJTreeMapService;

@RestController
@RequestMapping("/api/treemap")
public class JTreeMapController {

    private final JTreeMapRepository repository;
    private final StepRecorder recorder;
    private final TracedJTreeMapService treeMapService;

    public JTreeMapController(JTreeMapRepository repository) {
        this.repository = repository;
        this.recorder = new StepRecorder();
        this.treeMapService = new TracedJTreeMapService(repository, recorder);
    }

    @PostMapping("/overwriteOperations")
    public boolean overwriteOperations(@RequestBody ExecutionRequest<JTreeMapOperation> request) {
        if(!treeMapService.deleteAllOperations())
            return false;

        for(JTreeMapOperation op : request.getOperations()) {
            treeMapService.saveOperation(op);
        }
        return true;
    }

    @GetMapping("/getAllOperations")
    public List<JTreeMapOperation> getAllOperations() {
        return treeMapService.getAllOperations();
    }

    @PostMapping("/execute") // POST localhost:8080/api/treemap/execute
    public ExecutionResponse execute(@RequestBody ExecutionRequest<JTreeMapOperation> request) {

        for(JTreeMapOperation op : request.getOperations()) {
            try{
                switch (op.getName()) {
                    case "insert" -> {

                        if(!treeMapService.insert((int) op.getArguments().get(0), (String) op.getArguments().get(1)))
                        {
                            throw new IllegalCallerException("steps not recorded.!");
                        }
                    }


                    case "delete" -> {

                        if(!treeMapService.delete((int) op.getArguments().get(0)))
                        {
                            throw new IllegalCallerException("steps not recorded.!");
                        }

                    }

                    case "search" -> {

                        if(!treeMapService.search((int) op.getArguments().get(0)))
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
