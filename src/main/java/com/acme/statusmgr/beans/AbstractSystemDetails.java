package com.acme.statusmgr.beans;

import com.acme.statusmgr.SystemStatus;

public abstract class AbstractSystemDetails implements BasicServerDetails{
    protected static SystemStatus systemStatus;
    private final long id;
    private final String contentHeader;
    public SystemStatus getSystemStatus() {
        return systemStatus;
    }

    public AbstractSystemDetails(long id, String contentHeader){
            this.id = id;
            this.contentHeader = contentHeader;
    }

    public static void setSystemStatus(SystemStatus systemStatus) {
        AbstractSystemDetails.systemStatus = systemStatus;
    }


    @Override
    public long getId() {
        return id;
    }

    @Override
    public String getContentHeader() {
        return contentHeader;
    }

    @Override
    public abstract String getStatusDesc();
    @Override
    public abstract Integer getRequestCost();
}
