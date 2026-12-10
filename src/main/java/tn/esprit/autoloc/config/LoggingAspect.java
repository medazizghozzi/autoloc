package tn.esprit.autoloc.config;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
public class LoggingAspect {

    private static final Logger log = LoggerFactory.getLogger(LoggingAspect.class);

    // Toutes les méthodes de la couche service (interfaces + impls)
    @Pointcut("execution(* tn.esprit.autoloc.service..*.*(..))")
    public void serviceLayer() {}

    @Before("serviceLayer()")
    public void logAvant(JoinPoint joinPoint) {
        String methode = joinPoint.getSignature().getDeclaringType().getSimpleName()
                + "." + joinPoint.getSignature().getName();
        log.info("[LOGGING] AVANT  -> {} | paramètres = {}", methode, Arrays.toString(joinPoint.getArgs()));
    }

    @After("serviceLayer()")
    public void logApres(JoinPoint joinPoint) {
        String methode = joinPoint.getSignature().getDeclaringType().getSimpleName()
                + "." + joinPoint.getSignature().getName();
        log.info("[LOGGING] APRES  <- {} terminée", methode);
    }
}