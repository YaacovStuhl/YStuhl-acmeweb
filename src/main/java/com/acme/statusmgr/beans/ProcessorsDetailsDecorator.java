package com.acme.statusmgr.beans;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ProcessorsDetailsDecorator extends AbstractSystemDetails {
    BasicServerDetails basicServerDetails;
    Logger logger = LoggerFactory.getLogger(ProcessorsDetailsDecorator.class);
    public ProcessorsDetailsDecorator(BasicServerDetails basicServerDetails) {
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
        int processors = super.getSystemStatus().getAvailableProcessors();
        String end = ", and there are " +  processors + " processors available";
        return beg + end;
    }

    @Override
    public Integer getRequestCost() {
        return AbstractSystemDetails.getPricingFacade().getProcessorsDetailCost() + basicServerDetails.getRequestCost();
    }
}
