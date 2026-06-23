package com.nexusqa.context;

import java.time.Instant;
import java.util.UUID;

public final class ExecutionContext {

    private final String runId;
    private final Instant suiteStartTime;
    // buildNumber and gitCommitId will be added in a later CI/CD milestone

    public ExecutionContext() {
        this.runId = UUID.randomUUID().toString();
        this.suiteStartTime = Instant.now();
    }

    public String getRunId() {
        return runId;
    }

    public Instant getSuiteStartTime() {
        return suiteStartTime;
    }
}
