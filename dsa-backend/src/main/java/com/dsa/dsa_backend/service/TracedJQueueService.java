package com.dsa.dsa_backend.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.dsa.collections.exceptions.ListEmptyException;
import com.dsa.collections.linear.JLinkedQueue;
import com.dsa.dsa_backend.model.*;
import com.dsa.dsa_backend.repository.JQueueRepository;

public class TracedJQueueService {
    private final JLinkedQueue<Integer> queue;
    private final StepRecorder recorder;
    private final JQueueRepository repository;

    public TracedJQueueService(JQueueRepository repository, StepRecorder recorder) {
        this.repository = repository;
        this.queue = new JLinkedQueue<>();
        this.recorder = recorder;
    }

    /**
     * Database related functions
     */
    // call once to store one operation
    public JQueueOperation saveOperation(JQueueOperation op) {
        return repository.save(op);
    }

    // call once to get all stored operations
    public List<JQueueOperation> getAllOperations() {
        return repository.findAll();
    }

    // call once to delete all stored data
    public boolean deleteAllOperations() {
        repository.deleteAll();
        return true;
    }

    private List<Object> snapshot() {
        List<Object> updated_list = new ArrayList<>();

        for(int i=0; i<queue.size(); i++)
            updated_list.add(queue.get(i));

        return updated_list;
    }

    //Enqueue, dequeue, peek, 

    public boolean enqueue(int element) {
        queue.enqueue(element);

        recorder.addRecord(
            StepType.ADD,
            snapshot(),
            new int[] {queue.size()-1},
            Map.of(),
            "Enqueue element in queue (FIRST IN)"
        );

        return true;
    }

    public boolean dequeue() {
        try {
            queue.dequeue();

            recorder.addRecord(
                StepType.REMOVE,
                snapshot(),
                new int[] {0},
                Map.of(),
                "Dequeue element from queue (FIRST OUT)"
            );
        } catch(ListEmptyException e) {
            recorder.addRecord(
                StepType.FAILED,
                snapshot(),
                new int[] {},
                Map.of(),
                "Dequeue failed, queue is empty"
            );
        }

        return true;
    }

    public boolean peek() {
        Integer element = null;

        try {
            element = queue.peek();

            recorder.addRecord(
                StepType.GET,
                snapshot(),
                new int[] {0},
                Map.of(),
                "Peek element from queue (FIRST): " + element
            );
        } catch(ListEmptyException e) {
            recorder.addRecord(
                StepType.FAILED,
                snapshot(),
                new int[] {},
                Map.of(),
                "Peek failed, queue is empty"
            );
        }

        return true;
    }


    
}
