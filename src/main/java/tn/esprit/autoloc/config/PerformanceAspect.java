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

    private static final Logger log = LoggerFactory.getLogger(PerformanceAspect.class);

    private static final long SEUIL_MS = 1000;

    @Around("execution(* tn.esprit.autoloc.service..*.*(..))")
    public Object mesurerTemps(ProceedingJoinPoint pjp) throws Throwable {
        String methode = pjp.getSignature().getDeclaringType().getSimpleName()
                + "." + pjp.getSignature().getName();

        long debut = System.currentTimeMillis();
        try {
            return pjp.proceed();                       // exécute la vraie méthode et renvoie son résultat
        } finally {
            long duree = System.currentTimeMillis() - debut;
            if (duree > SEUIL_MS) {
                log.warn("[PERFORMANCE] LENTE : {} a pris {} ms (seuil = {} ms)", methode, duree, SEUIL_MS);
            } else {
                log.info("[PERFORMANCE] {} exécutée en {} ms", methode, duree);
            }
        }
    }
}