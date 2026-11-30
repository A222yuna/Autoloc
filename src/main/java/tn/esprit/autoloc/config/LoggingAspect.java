package tn.esprit.autoloc.config;


import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component // bch spring yasn3 bin
@Slf4j // ll journalisation bch njmo n5dmo bl Logs
public class LoggingAspect {

    @Before("execution(* tn.esprit.autoloc.service.*.*(..))")
    public void logBefore(JoinPoint joinPoint){
        String methodName = joinPoint.getSignature().getName();
        Object[]parameters = joinPoint.getArgs();
        log.info("Before - Methode appelee :" + methodName);
    }

    @After("execution(* tn.esprit.autoloc.service.*.*(..))")
    public void logAfter(JoinPoint joinPoint) {
        log.info("After - Methode terminee : {}", joinPoint.getSignature().getName());
    }


}
