package com.oplus.permission;

public class OplusPermissionCheckInjector {
    private static final com.oplus.permission.OplusPermissionCheckInjector INSTANCE = new com.oplus.permission.OplusPermissionCheckInjector();
    public OplusPermissionCheckInjector() {}
    public static com.oplus.permission.OplusPermissionCheckInjector getInstance() { return INSTANCE; }
}
