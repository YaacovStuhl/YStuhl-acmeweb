package com.acme.statusmgr.beans;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TempLocationDetailsDecorator extends AbstractSystemDetails{
    BasicServerDetails basicServerDetails;
    Logger logger = LoggerFactory.getLogger(TempLocationDetailsDecorator.class);
    public TempLocationDetailsDecorator(BasicServerDetails basicServerDetails) {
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
        String location = super.getSystemStatus().getTempLocation();
        String end = ", and the server's temp file location is " + location;
        return beg + end;
    }

    @Override
    public Integer getRequestCost() {
        return AbstractSystemDetails.getPricingFacade().getTempLocationDetailCost() + basicServerDetails.getRequestCost();
    }
}
