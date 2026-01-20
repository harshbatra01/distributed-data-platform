package com.platform.core;

import java.time.Instant;
import java.util.UUID;

public class Job {
    private final String id;
    private final String name;
    private final Instant createdAt;
    private JobStatus status;

    public Job(String name) {
        this.id = UUID.randomUUID().toString();
        this.name = name;
        this.createdAt = Instant.now();
        this.status = JobStatus.PENDING;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public Instant getCreatedAt() { return createdAt; }
    public JobStatus getStatus() { return status; }
    public void setStatus(JobStatus status) { this.status = status; }
}

