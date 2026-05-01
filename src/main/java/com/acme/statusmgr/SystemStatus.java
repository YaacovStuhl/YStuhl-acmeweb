package com.acme.statusmgr;

public interface SystemStatus {
    int getAvailableProcessors();

    long getFreeJvmMemory();

    long getTotalJvmMemory();

    String getJreVersion();

    String getTempLocation();
}
