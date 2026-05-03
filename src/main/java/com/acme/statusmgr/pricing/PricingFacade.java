package com.acme.statusmgr.pricing;

/**
 * Billing rates for status requests. Separate from {@link com.acme.statusmgr.SystemStatus}
 * so measured values and pricing can change independently (Story #5).
 */
public interface PricingFacade {

    int getBaseRequestCost();

    int getProcessorsDetailCost();

    int getFreeJvmMemoryDetailCost();

    int getTotalJvmMemoryDetailCost();

    int getJreVersionDetailCost();

    int getTempLocationDetailCost();
}
