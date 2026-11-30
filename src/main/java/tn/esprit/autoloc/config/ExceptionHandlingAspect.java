package tn.esprit.autoloc.config;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class ExceptionHandlingAspect {

    private static final Logger logger = LoggerFactory.getLogger(ExceptionHandlingAspect.class);

    @AfterThrowing(
            pointcut = "execution(* tn.esprit.autoloc.service..*(..))",
            throwing = "exception"   // ← lie le paramètre "exception" ci-dessous
    )
    public void logException(JoinPoint joinPoint, Throwable exception) {
        String nomMethode = joinPoint.getSignature().getName();

        logger.error(" Exception dans la méthode : {}", nomMethode);
        logger.error("   Type : {}", exception.getClass().getName());
        logger.error("   Message : {}", exception.getMessage());
    }
}