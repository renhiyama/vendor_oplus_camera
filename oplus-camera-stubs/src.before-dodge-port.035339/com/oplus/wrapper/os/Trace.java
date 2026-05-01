// MANUAL-STUB: needed for IPU SDK classloader (it can't see classes31).
package com.oplus.wrapper.os;

public class Trace {
    public static final long TRACE_TAG_VIEW = 1L << 3;
    public Trace() {}
    public static void traceBegin(long tag, String name) {}
    public static void traceEnd(long tag) {}
    public static void traceCounter(long tag, String name, int value) {}
    public static void asyncTraceBegin(long tag, String name, int cookie) {}
    public static void asyncTraceEnd(long tag, String name, int cookie) {}
}
