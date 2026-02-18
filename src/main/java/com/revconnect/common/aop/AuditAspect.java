package com.revconnect.common.aop;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.aspectj.lang.annotation.*;
import org.aspectj.lang.JoinPoint;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class AuditAspect {

    private static final Logger logger =
            LogManager.getLogger(AuditAspect.class);

    @AfterReturning("@annotation(audit)")
    public void logAudit(JoinPoint joinPoint, Audit audit) {

        String methodName = joinPoint.getSignature().getName();
        String action = audit.action();

        logger.info("AUDIT LOG -> Action: {} | Method: {}",
                action,
                methodName);
    }
}
