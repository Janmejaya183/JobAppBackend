package com.telusko.spring_boot_rest_JobApp.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class LoggingAspect {
    private static final Logger LOGGER = LoggerFactory.getLogger(LoggingAspect.class);

    // return type, class-name.method-name(args)
    @Before("execution(* com.telusko.spring_boot_rest_JobApp.service.JobService.getJob(..))")
    public void logMethodCall(JoinPoint jp){
        LOGGER.info("Method Called"+jp.getSignature().getName());

    }

    @After("execution(* com.telusko.spring_boot_rest_JobApp.service.JobService.getJob(..))  || execution(* com.telusko.spring_boot_rest_JobApp.service.JobService.getJob(..))")
    public void logMethodExecuted(JoinPoint jp){
        LOGGER.info("Method Executed"+jp.getSignature().getName());

    }

    @AfterThrowing("execution(* com.telusko.spring_boot_rest_JobApp.service.JobService.getJob(..))  || execution(* com.telusko.spring_boot_rest_JobApp.service.JobService.getJob(..))")
    public void logMethodCrash(JoinPoint jp){
        LOGGER.info("Method has some issue"+jp.getSignature().getName());

    }

    @AfterReturning("execution(* com.telusko.spring_boot_rest_JobApp.service.JobService.getJob(..))  || execution(* com.telusko.spring_boot_rest_JobApp.service.JobService.getJob(..))")
    public void logMethodExecutedSuccess(JoinPoint jp){
        LOGGER.info("Method Running Successfully"+jp.getSignature().getName());

    }
}
