package com.platform;

import com.platform.service.JobService;
import com.platform.core.Job;
import com.platform.core.JobResult;

public class JobServiceTest {
    public static void main(String[] args) {
        JobService service = new JobService();
        Job job = service.createJob("test");
        JobResult result = service.completeJob(job.getId(), true, "ok");
        if (!result.isSuccess()) {
            throw new RuntimeException("Test failed");
        }
    }
}

