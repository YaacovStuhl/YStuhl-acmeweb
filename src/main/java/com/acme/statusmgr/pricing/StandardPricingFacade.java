package com.acme.statusmgr.pricing;

/**
 * Table-driven penny costs; replace with config/DB-backed implementation later if needed.
 */
public class StandardPricingFacade implements PricingFacade {

    @Override
    public int getBaseRequestCost() {
        return 1;
    }

    @Override
    public int getProcessorsDetailCost() {
        return 3;
    }

    @Override
    public int getFreeJvmMemoryDetailCost() {
        return 7;
    }

    @Override
    public int getTotalJvmMemoryDetailCost() {
        return 13;
    }

    @Override
    public int getJreVersionDetailCost() {
        return 19;
    }

    @Override
    public int getTempLocationDetailCost() {
        return 29;
    }
}
