package com.acme.statusmgr.beans;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TempLocationDetailsDecorator implements BasicServerDetails{
    BasicServerDetails basicServerDetails;
    Logger logger = LoggerFactory.getLogger(TempLocationDetailsDecorator.class);
    final Integer requestcost = 29;
    public TempLocationDetailsDecorator(BasicServerDetails basicServerDetails) {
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
        String location = System.getenv("TEMP");
        String end = ", and the server's temp file location is " + location;
        return beg + end;
    }

    @Override
    public Integer getRequestCost() {
        return requestcost  + basicServerDetails.getRequestCost();
    }
}
