package com.acme.statusmgr.beans;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TotalJVMMemoryDetailsDecorator extends AbstractSystemDetails {
    BasicServerDetails basicServerDetails;
    Logger logger = LoggerFactory.getLogger(TotalJVMMemoryDetailsDecorator.class);
    public TotalJVMMemoryDetailsDecorator(BasicServerDetails basicServerDetails) {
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
        long totalMemory = super.getSystemStatus().getTotalJvmMemory();
        String end = ", and there is a total of " + totalMemory + " bytes of JVM memory" ;
        return beg + end;
    }

    @Override
    public Integer getRequestCost() {
        return AbstractSystemDetails.getPricingFacade().getTotalJvmMemoryDetailCost() + basicServerDetails.getRequestCost();
    }
}
