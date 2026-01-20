package com.platform.worker;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class WorkerPool {
    private final ExecutorService executor;

    public WorkerPool(int size) {
        this.executor = Executors.newFixedThreadPool(size);
    }

    public ExecutorService getExecutor() {
        return executor;
    }
}

