package com.cp.EmployeeDemo.demo.Aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class LoggingAspect {

    //@Before("execution(* com.cp.EmployeeDemo.demo.service.EmployeeService.getEmployee(..))")
    //@After("execution(* com.cp.EmployeeDemo.demo.service.EmployeeService.getEmployee(..))")
//    @Around("execution(* com.cp.EmployeeDemo.demo.service.EmployeeService.getEmployee(..))")
//    public void log() {
//        System.out.println("Aspect log called");
//
//        System.out.println("Aspect after log called");
//    }

//    @Around("execution(* com.cp.EmployeeDemo.demo.service.EmployeeService.getEmployee(..))")
//    public Object log(ProceedingJoinPoint joinPoint) throws Throwable {
//        System.out.println("Aspect log called");
//        //method joinpoint call
//        Object result = joinPoint.proceed();
//        System.out.println("Aspect after log called");
//        return result;
//    }

    //pointcut expression
    @Pointcut("execution(* com.cp.EmployeeDemo.demo.service.EmployeeService.getEmployee(..))")
    private void anyOldTransfer() {}

    @Around("anyOldTransfer()")
    public Object log(ProceedingJoinPoint joinPoint) throws Throwable {
        System.out.println("Aspect before log called");
        //method joinpoint call
        Object result = joinPoint.proceed();
        System.out.println("Aspect after log called");
        return result;
    }
}
