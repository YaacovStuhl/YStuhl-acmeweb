package com.acme.statusmgr.beans;

import com.acme.RealSystemStatus;
import com.acme.statusmgr.SystemStatus;
import com.acme.statusmgr.pricing.PricingFacade;
import com.acme.statusmgr.pricing.StandardPricingFacade;

public abstract class AbstractSystemDetails implements BasicServerDetails{
    /** Default for runtime; tests may replace via {@link #setSystemStatus(SystemStatus)}. */
    protected static SystemStatus systemStatus = new RealSystemStatus();
    /** Billing; independent of {@link #systemStatus}. */
    protected static PricingFacade pricingFacade = new StandardPricingFacade();
    private final long id;
    private final String contentHeader;
    public SystemStatus getSystemStatus() {
        return systemStatus;
    }

    public AbstractSystemDetails(long id, String contentHeader){
            this.id = id;
            this.contentHeader = contentHeader;
    }

    public static void setSystemStatus(SystemStatus systemStatus) {
        AbstractSystemDetails.systemStatus = systemStatus;
    }

    public static PricingFacade getPricingFacade() {
        return pricingFacade;
    }

    public static void setPricingFacade(PricingFacade pricingFacade) {
        AbstractSystemDetails.pricingFacade = pricingFacade;
    }


    @Override
    public long getId() {
        return id;
    }

    @Override
    public String getContentHeader() {
        return contentHeader;
    }

    @Override
    public abstract String getStatusDesc();
    @Override
    public abstract Integer getRequestCost();
}
