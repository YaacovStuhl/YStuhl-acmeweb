package com.acme.statusmgr.beans;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class JREVersionDetailsDecorator implements BasicServerDetails {
    BasicServerDetails basicServerDetails;
    Logger logger = LoggerFactory.getLogger(JREVersionDetailsDecorator.class);
    final Integer requestcost = 19;
    public JREVersionDetailsDecorator(BasicServerDetails basicServerDetails) {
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
        String version = System.getProperty("java.version");
        String end = ", and the JRE version is " + version;
        return beg + end;
    }

    @Override
    public Integer getRequestCost() {
        return requestcost + basicServerDetails.getRequestCost();
    }
}
