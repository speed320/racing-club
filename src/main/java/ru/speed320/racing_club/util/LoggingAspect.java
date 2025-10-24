package ru.speed320.racing_club.util;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
@Slf4j
public class LoggingAspect {

    @Pointcut("@within(org.springframework.web.bind.annotation.RestController)")
    public void anyRestController() {}

    @Around("anyRestController()")
    public Object logAround(ProceedingJoinPoint pjp) throws Throwable {
        long start = System.currentTimeMillis();
        try {
            Object result = pjp.proceed();
            log.info("OK {}.{} args={} time={}ms",
                    pjp.getSignature().getDeclaringType().getSimpleName(),
                    pjp.getSignature().getName(),
                    Arrays.toString(pjp.getArgs()),
                    System.currentTimeMillis() - start);
            return result;
        } catch (Throwable ex) {
            log.error("ERR {}.{} args={} ex={} time={}ms",
                    pjp.getSignature().getDeclaringType().getSimpleName(),
                    pjp.getSignature().getName(),
                    Arrays.toString(pjp.getArgs()),
                    ex.toString(),
                    System.currentTimeMillis() - start);
            throw ex;
        }
    }
}
