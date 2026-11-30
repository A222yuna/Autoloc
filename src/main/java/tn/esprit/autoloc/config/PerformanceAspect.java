package tn.esprit.autoloc.config;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class PerformanceAspect {

    private static final Logger logger = LoggerFactory.getLogger(PerformanceAspect.class);

    @Around("execution(* tn.esprit.autoloc.service..*(..))")
    public Object mesurerTemps(ProceedingJoinPoint joinPoint) throws Throwable {
        String nomMethode = joinPoint.getSignature().getName();

        // 1. Démarrer le chrono
        long debut = System.currentTimeMillis();

        // 2. Exécuter la vraie méthode → proceed()
        Object resultat = joinPoint.proceed();

        // 3. Arrêter le chrono
        long fin = System.currentTimeMillis();
        long duree = fin - debut;

        // 4. Afficher le temps
        logger.info(" Méthode {} exécutée en {} ms", nomMethode, duree);

        // 5. Signaler si trop lente (> 1000 ms)
        if (duree > 1000) {
            logger.warn(" ATTENTION : la méthode {} est lente ({} ms > 1000 ms)", nomMethode, duree);
        }

        // 6. Retourner le résultat
        return resultat;
    }
}