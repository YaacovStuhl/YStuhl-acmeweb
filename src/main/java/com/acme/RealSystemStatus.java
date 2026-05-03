package com.acme;

import com.acme.statusmgr.SystemStatus;

public class RealSystemStatus implements SystemStatus {

    public RealSystemStatus() {
    }

    public int getAvailableProcessors(){
        return Runtime.getRuntime().availableProcessors();
    }
    public long getFreeJvmMemory(){
        return Runtime.getRuntime().freeMemory();
    }
    public long getTotalJvmMemory(){
        return Runtime.getRuntime().totalMemory();
    }
    public String getJreVersion(){
        return System.getProperty("java.version");
    }
    public String getTempLocation(){
        return System.getenv("TEMP");
    }
}
