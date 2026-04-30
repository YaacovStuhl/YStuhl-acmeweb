package com.acme.statusmgr.beans;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TotalJVMMemoryDetailsDecorator implements BasicServerDetails {
    BasicServerDetails basicServerDetails;
    Logger logger = LoggerFactory.getLogger(TotalJVMMemoryDetailsDecorator.class);
    final Integer requestcost = 13;
    public TotalJVMMemoryDetailsDecorator(BasicServerDetails basicServerDetails) {
        this.basicServerDetails = basicServerDetails;
    }

    @Override
    public long getId() {
        return  basicServerDetails.getId();
    }

    @Override
    public String getContentHeader() {
        return basicServerDetails.getContentHeader();
    }

    @Override
    public String getStatusDesc() {
        String beg =  basicServerDetails.getStatusDesc();
        long totalMemory = Runtime.getRuntime().totalMemory();
        String end = ", and there is a total of " + totalMemory + " bytes of JVM memory" ;
        return beg + end;
    }

    @Override
    public Integer getRequestCost() {
        return requestcost + basicServerDetails.getRequestCost();
    }
}
