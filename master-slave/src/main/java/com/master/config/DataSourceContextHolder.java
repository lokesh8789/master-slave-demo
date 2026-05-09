package com.master.config;

import com.master.enums.DataSourceType;

public class DataSourceContextHolder {

    private static final ThreadLocal<DataSourceType> context = new ThreadLocal<>();

    public static void set(DataSourceType dbType) {
        context.set(dbType);
    }

    public static DataSourceType get() {
        return context.get();
    }

    public static void clear() {
        context.remove();
    }
}
