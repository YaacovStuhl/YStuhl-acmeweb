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
        String end =  ", and the JRE version is 15.0.2+7-27";
        return beg + end;
    }

    @Override
    public Integer getRequestCost() {
        return requestcost + basicServerDetails.getRequestCost();
    }
}
