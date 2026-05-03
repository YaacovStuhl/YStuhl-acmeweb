package com.acme.statusmgr.beans;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class JREVersionDetailsDecorator extends AbstractSystemDetails {
    BasicServerDetails basicServerDetails;
    Logger logger = LoggerFactory.getLogger(JREVersionDetailsDecorator.class);
    public JREVersionDetailsDecorator(BasicServerDetails basicServerDetails) {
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
        String version = super.getSystemStatus().getJreVersion();
        String end = ", and the JRE version is " + version;
        return beg + end;
    }

    @Override
    public Integer getRequestCost() {
        return AbstractSystemDetails.getPricingFacade().getJreVersionDetailCost() + basicServerDetails.getRequestCost();
    }
}
