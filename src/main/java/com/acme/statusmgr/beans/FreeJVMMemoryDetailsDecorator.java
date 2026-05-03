package com.acme.statusmgr.beans;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class FreeJVMMemoryDetailsDecorator extends AbstractSystemDetails{
    BasicServerDetails basicServerDetails;
    Logger logger = LoggerFactory.getLogger(FreeJVMMemoryDetailsDecorator.class);
    public FreeJVMMemoryDetailsDecorator(BasicServerDetails basicServerDetails) {
        super(0,null);//Placeholder values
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
        long freeMemory = super.getSystemStatus().getFreeJvmMemory();
        String end = ", and there are " + freeMemory + " bytes of JVM memory free" ;
        return beg + end;
    }

    @Override
    public Integer getRequestCost() {
        return AbstractSystemDetails.getPricingFacade().getFreeJvmMemoryDetailCost() + basicServerDetails.getRequestCost();
    }
}
