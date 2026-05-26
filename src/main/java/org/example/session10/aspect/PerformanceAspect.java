package org.example.session10.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Slf4j
@Aspect
@Component
public class PerformanceAspect {

    @Around("execution(* org.example.session10.service.InventoryService.*(..))")
    public Object measurePerformance(ProceedingJoinPoint joinPoint) throws Throwable {
        long startTime = System.currentTimeMillis();
        String methodName = joinPoint.getSignature().getName();

        try {
            Object result = joinPoint.proceed();
            long executionTime = System.currentTimeMillis() - startTime;

            log.info("Hàm {} chạy mất {} ms", methodName, executionTime);

            if (executionTime > 500) {
                log.warn("[Performance Alert] Hàm {} quá chậm ({} ms)", methodName, executionTime);
            }
            return result;

        } catch (Exception e) {
            long executionTime = System.currentTimeMillis() - startTime;
            log.error("Hàm {} lỗi sau {} ms", methodName, executionTime, e);
            throw e;
        }
    }
}