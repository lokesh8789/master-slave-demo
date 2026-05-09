package com.master.config;

import com.master.enums.DataSourceType;
import com.master.util.ContextKeys;
import org.springframework.lang.NonNull;
import org.springframework.r2dbc.connection.lookup.AbstractRoutingConnectionFactory;
import reactor.core.publisher.Mono;

public class RoutingConnectionFactory extends AbstractRoutingConnectionFactory {

    @Override
    @NonNull
    protected Mono<Object> determineCurrentLookupKey() {
        return Mono.deferContextual(ctx -> {
            Object key = ctx.getOrDefault(ContextKeys.DB_TYPE, DataSourceType.MASTER);
            System.out.println("Using DB: " + key);
            return Mono.justOrEmpty(key);
        });
    }
}
