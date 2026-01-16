package com.company.search.config;

public class TenantContext {
    private static final ThreadLocal<String> T = new ThreadLocal<>();

    public static void set(String v) {
        T.set(v);
    }

    public static String get() {
        return T.get();
    }

    public static void clear() {
        T.remove();
    }
}