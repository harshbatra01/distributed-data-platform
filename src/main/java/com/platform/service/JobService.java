package com.platform.service;

import com.platform.core.Job;
import com.platform.core.JobResult;
import com.platform.core.JobStatus;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class JobService {
    private final Map<String, Job> jobs = new ConcurrentHashMap<>();

    public Job createJob(String name) {
        Job job = new Job(name);
        jobs.put(job.getId(), job);
        return job;
    }

    public Job getJob(String id) {
        return jobs.get(id);
    }

    public JobResult completeJob(String id, boolean success, String message) {
        Job job = jobs.get(id);
        if (job == null) {
            return new JobResult(id, false, "Not found");
        }
        job.setStatus(success ? JobStatus.COMPLETED : JobStatus.FAILED);
        return new JobResult(id, success, message);
    }
}

