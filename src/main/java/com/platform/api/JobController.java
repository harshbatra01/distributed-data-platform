package com.platform.api;

import com.platform.service.JobService;
import com.platform.core.Job;
import com.platform.core.JobResult;

public class JobController {
    private final JobService jobService;

    public JobController(JobService jobService) {
        this.jobService = jobService;
    }

    public Job submit(String name) {
        return jobService.createJob(name);
    }

    public JobResult complete(String id, boolean success, String message) {
        return jobService.completeJob(id, success, message);
    }
}

