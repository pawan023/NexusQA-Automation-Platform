package com.nexusqa.context;

public final class TestContextManager {

    private static final ThreadLocal<TestContext> contextThreadLocal = new ThreadLocal<>();

    private TestContextManager() {
        // Private constructor to prevent instantiation
    }

    public static TestContext getContext() {
        return contextThreadLocal.get();
    }

    public static void setContext(TestContext context) {
        contextThreadLocal.set(context);
    }

    public static void clearContext() {
        contextThreadLocal.remove();
    }
}
