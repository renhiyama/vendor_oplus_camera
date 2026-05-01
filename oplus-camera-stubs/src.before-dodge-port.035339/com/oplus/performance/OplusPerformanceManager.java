package com.oplus.performance;

public class OplusPerformanceManager {
    private static final com.oplus.performance.OplusPerformanceManager INSTANCE = new com.oplus.performance.OplusPerformanceManager();
    public OplusPerformanceManager() {}
    public static com.oplus.performance.OplusPerformanceManager getInstance() { return INSTANCE; }
}
