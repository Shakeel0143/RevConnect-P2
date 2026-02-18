package com.revconnect.common.aop;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.aspectj.lang.*;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

    private static final Logger logger =
            LogManager.getLogger(LoggingAspect.class);

    // Apply to all service classes in project
    @Pointcut("execution(* com.revconnect..service..*(..))")
    public void serviceLayer() {}

    @Around("serviceLayer()")
    public Object logAround(ProceedingJoinPoint joinPoint) throws Throwable {

        long start = System.currentTimeMillis();

        logger.info("Entering method: {}",
                joinPoint.getSignature().toShortString());

        Object result = joinPoint.proceed();

        long executionTime = System.currentTimeMillis() - start;

        logger.info("Exiting method: {} | Execution time: {} ms",
                joinPoint.getSignature().toShortString(),
                executionTime);

        return result;
    }
}
