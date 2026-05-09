package com.master.config;

import org.springframework.jdbc.datasource.lookup.AbstractRoutingDataSource;

public class RoutingDataSource extends AbstractRoutingDataSource {

    @Override
    protected Object determineCurrentLookupKey() {
        Object key = DataSourceContextHolder.get();
        System.out.println("Using DB: " + key);
        return key;
    }
}
