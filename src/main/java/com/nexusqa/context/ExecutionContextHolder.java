package com.nexusqa.context;

public final class ExecutionContextHolder {

    private static ExecutionContext context;

    private ExecutionContextHolder() {
        // Private constructor to prevent instantiation
    }

    public static ExecutionContext getContext() {
        return context;
    }

    public static void setContext(ExecutionContext executionContext) {
        context = executionContext;
    }
}
