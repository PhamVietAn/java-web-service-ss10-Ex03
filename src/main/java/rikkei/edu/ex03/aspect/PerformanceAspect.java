package rikkei.edu.ex03.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Slf4j
@Aspect
@Component
public class PerformanceAspect {

    @Around("execution(* rikkei.edu.ex03.service.InventoryService.*(..))")
    public Object measureInventoryServicePerformance(ProceedingJoinPoint joinPoint) throws Throwable {

        long startTime = System.currentTimeMillis();
        String methodName = joinPoint.getSignature().getName();

        try {
            Object result = joinPoint.proceed();

            long executionTime = System.currentTimeMillis() - startTime;

            log.info(
                    "Hàm {} chạy mất {} ms",
                    methodName,
                    executionTime
            );

            if (executionTime > 500) {
                log.warn(
                        "[Performance Alert] Hàm {} quá chậm {} ms",
                        methodName,
                        executionTime
                );
            }

            return result;

        } catch (Exception e) {
            long executionTime = System.currentTimeMillis() - startTime;

            log.error(
                    "Lỗi khi thực thi hàm {} sau {} ms",
                    methodName,
                    executionTime,
                    e
            );

            throw e;
        }
    }
}