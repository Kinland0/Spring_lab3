
package com.example.house;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class WarehouseAspect {

    @Before("execution(* com.example.house.model.Warehouse.get(..))")
    public void beforeGet(JoinPoint joinPoint) {
        System.out.println("До выполнения метода: " + joinPoint.getSignature().getName());
        Object[] args = joinPoint.getArgs();
        System.out.println("Аргументы: ");
        for (Object arg : args) {
            System.out.println(arg);
        }
    }

    @AfterReturning(pointcut = "execution(* com.example.house.model.Warehouse.get(..))", returning = "result")
    public void afterReturningGet(JoinPoint joinPoint, Object result) {
        System.out.println("После успешного выполнения: получен " + result.getClass().getSimpleName());
    }

    @AfterThrowing(pointcut = "execution(* com.example.house.model.Warehouse.get(..))", throwing = "exception")
    public void afterThrowingGet(JoinPoint joinPoint, Exception exception) {
        System.out.println("Произошло исключение: " + exception.getMessage());
    }

    @After("execution(* com.example.house.model.Warehouse.get(..))")
    public void afterGet(JoinPoint joinPoint) {
        System.out.println("Блок finally выполнен после метода получения");
    }

    @Around("execution(* com.example.house.model.Warehouse.put(..))")
    public Object aroundPut(ProceedingJoinPoint joinPoint) throws Throwable {
        System.out.println("Around - до метода помещения");
        try {
            Object result = joinPoint.proceed();
            System.out.println("Around - после метода помещения");
            return result;
        } catch (Exception e) {
            System.out.println("Around - исключение в методе помещения: " + e.getMessage());
            throw e;
        }
    }
}