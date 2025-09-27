package com.Sathya.RestApi.Aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggedAspect {
	
	@Before("execution(* com.yourproject.service.*.*(..))")
    public void logBeforeMethod(JoinPoint joinPoint) {
        System.out.println("📌 Method called: " + joinPoint.getSignature().getName());
    }


}
