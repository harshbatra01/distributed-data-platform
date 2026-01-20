package com.platform.core;

public class JobResult {
    private final String jobId;
    private final boolean success;
    private final String message;

    public JobResult(String jobId, boolean success, String message) {
        this.jobId = jobId;
        this.success = success;
        this.message = message;
    }

    public String getJobId() { return jobId; }
    public boolean isSuccess() { return success; }
    public String getMessage() { return message; }
}

