package com.project.ToEgypt.aspects;


import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Slf4j
@Aspect
@Component
public class PerformanceAspect {

    @Around("execution(* com.project.ToEgypt.services..*(..))")
    public Object measureExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable{
        log.info(joinPoint.getSignature().toString(),"method start");

        long start = System.currentTimeMillis();

        Object result = joinPoint.proceed();  //runn actual method

        long end = System.currentTimeMillis();

        log.info("{} executed in {} ms",
                joinPoint.getSignature(),
                (end - start));

        return result;

    }
}
