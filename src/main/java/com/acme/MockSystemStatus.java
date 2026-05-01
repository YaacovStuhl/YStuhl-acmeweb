package com.acme;

import com.acme.statusmgr.SystemStatus;
import com.acme.statusmgr.beans.BasicServerDetails;

public class MockSystemStatus implements SystemStatus {
    BasicServerDetails basicServerDetails;
    public MockSystemStatus(BasicServerDetails basicServerDetails) {
        this.basicServerDetails = basicServerDetails;
    }
    @Override
    public int getAvailableProcessors() {
        return 4;
    }

    @Override
    public long getFreeJvmMemory() {
        return 127268272;
    }

    @Override
    public long getTotalJvmMemory() {
        return 159383552;
    }

    @Override
    public String getJreVersion() {
        return "15.0.2+7-27";
    }

    @Override
    public String getTempLocation() {
        return "M:\\\\\\\\AppData\\\\\\\\Local\\\\\\\\Temp";
    }
}
