package com.oplus.multiuser;

public class OplusMultiUserStatisticsManager {
    private static final com.oplus.multiuser.OplusMultiUserStatisticsManager INSTANCE = new com.oplus.multiuser.OplusMultiUserStatisticsManager();
    public OplusMultiUserStatisticsManager() {}
    public static com.oplus.multiuser.OplusMultiUserStatisticsManager getInstance() { return INSTANCE; }
}
