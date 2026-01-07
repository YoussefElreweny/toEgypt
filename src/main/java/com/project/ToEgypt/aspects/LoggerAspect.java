package com.project.ToEgypt.aspects;


import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Slf4j
@Aspect
@Component
public class LoggerAspect {

    // Run before any controller method
    @Before("execution(* com.project.ToEgypt.controllers..*(..))")
    public void logBeforeController(JoinPoint joinPoint) {
        log.info("Entering Controller: {}", joinPoint.getSignature());
    }


    // Run after any service method
    @AfterReturning(
            pointcut = "execution(* com.project.ToEgypt.services..*(..))",
            returning = "result"
    )
    public void logAfterService(JoinPoint joinPoint, Object result) {
        log.info("✅ Service executed: {}", joinPoint.getSignature());
    }
}
