package com.acme.statusmgr;

/** Measured / reported system values only (no billing). */
public interface SystemStatus {
    int getAvailableProcessors();

    long getFreeJvmMemory();

    long getTotalJvmMemory();

    String getJreVersion();

    String getTempLocation();
}
