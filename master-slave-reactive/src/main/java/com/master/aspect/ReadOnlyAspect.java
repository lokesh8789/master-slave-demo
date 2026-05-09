package com.master.aspect;

import com.master.enums.DataSourceType;
import com.master.util.ContextKeys;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Aspect
@Component
@Order(Ordered.HIGHEST_PRECEDENCE)
public class ReadOnlyAspect {

    @Around("@annotation(ReadOnly)")
    public Object around(ProceedingJoinPoint pjp) throws Throwable {
        Object result = pjp.proceed();
        if (result instanceof Mono<?> mono) {
            return mono.contextWrite(ctx -> ctx.put(ContextKeys.DB_TYPE, DataSourceType.SLAVE));
        }
        if (result instanceof Flux<?> flux) {
            return flux.contextWrite(ctx -> ctx.put(ContextKeys.DB_TYPE, DataSourceType.SLAVE));
        }
        return result;
    }
}
