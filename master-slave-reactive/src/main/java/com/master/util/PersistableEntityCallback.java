package com.master.util;

import com.master.entity.ManualIdEntity;
import org.reactivestreams.Publisher;
import org.springframework.data.r2dbc.mapping.event.AfterConvertCallback;
import org.springframework.data.relational.core.sql.SqlIdentifier;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

@Component
public class PersistableEntityCallback implements AfterConvertCallback<ManualIdEntity<?>> {

    @Override
    @NonNull
    public Publisher<ManualIdEntity<?>> onAfterConvert(ManualIdEntity<?> entity, @NonNull SqlIdentifier table) {
        entity.setNew(false);
        return Mono.just(entity);
    }
}
