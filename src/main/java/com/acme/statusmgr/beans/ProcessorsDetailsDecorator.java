package com.acme.statusmgr.beans;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ProcessorsDetailsDecorator implements BasicServerDetails {
    BasicServerDetails basicServerDetails;
    Logger logger = LoggerFactory.getLogger(ProcessorsDetailsDecorator.class);
    final Integer requestcost = 3;
    public ProcessorsDetailsDecorator(BasicServerDetails basicServerDetails) {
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
        int processors = Runtime.getRuntime().availableProcessors();
        String end = ", and there are " +  processors + " processors available";
        return beg + end;
    }

    @Override
    public Integer getRequestCost() {
        return requestcost + basicServerDetails.getRequestCost();
    }
}
