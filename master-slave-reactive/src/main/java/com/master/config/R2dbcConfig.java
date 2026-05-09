package com.master.config;

import com.master.enums.DataSourceType;
import io.r2dbc.spi.ConnectionFactories;
import io.r2dbc.spi.ConnectionFactory;
import io.r2dbc.spi.ConnectionFactoryOptions;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.r2dbc.R2dbcProperties;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.data.r2dbc.repository.config.EnableR2dbcRepositories;

import java.util.HashMap;
import java.util.Map;

@Configuration
public class R2dbcConfig {

    @Bean
    @ConfigurationProperties("spring.r2dbc.master")
    public R2dbcProperties masterProperties() {
        return new R2dbcProperties();
    }

    @Bean
    @ConfigurationProperties("spring.r2dbc.slave")
    public R2dbcProperties slaveProperties() {
        return new R2dbcProperties();
    }

    @Bean
    public ConnectionFactory masterConnectionFactory(@Qualifier("masterProperties") R2dbcProperties properties) {
        ConnectionFactoryOptions options = ConnectionFactoryOptions.parse(properties.getUrl())
                        .mutate()
                        .option(ConnectionFactoryOptions.USER, properties.getUsername())
                        .option(ConnectionFactoryOptions.PASSWORD, properties.getPassword())
                        .build();

        return ConnectionFactories.get(options);
    }

    @Bean
    public ConnectionFactory slaveConnectionFactory(@Qualifier("slaveProperties") R2dbcProperties properties) {
        ConnectionFactoryOptions options = ConnectionFactoryOptions.parse(properties.getUrl())
                        .mutate()
                        .option(ConnectionFactoryOptions.USER, properties.getUsername())
                        .option(ConnectionFactoryOptions.PASSWORD, properties.getPassword())
                        .build();

        return ConnectionFactories.get(options);
    }

    @Bean
    @Primary
    public ConnectionFactory routingConnectionFactory(@Qualifier("masterConnectionFactory") ConnectionFactory master,
                                                      @Qualifier("slaveConnectionFactory") ConnectionFactory slave) {

        Map<Object, Object> map = new HashMap<>();
        map.put(DataSourceType.MASTER, master);
        map.put(DataSourceType.SLAVE, slave);

        RoutingConnectionFactory routing = new RoutingConnectionFactory();
        routing.setTargetConnectionFactories(map);
        routing.setDefaultTargetConnectionFactory(master);
        routing.afterPropertiesSet();
        return routing;
    }

}
