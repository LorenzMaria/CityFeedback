package de.CityFeedbackSystem.beschwerdemanagement.infrastructure.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

// Technischer Querschnittsaspekt: misst den Anwendungsfall BeschwerdeEinreichen
// und protokolliert Erfolg oder Fehler, ohne die Fachlogik zu verändern.
@Aspect
@Component
public class BeschwerdeEinreichenPerformanceAspect {

    private static final Logger LOG =
        LoggerFactory.getLogger(BeschwerdeEinreichenPerformanceAspect.class);

    @Around("execution(* de.CityFeedbackSystem.beschwerdemanagement.application.services."
        + "BeschwerdeService.beschwerdeEinreichen(..))")
    public Object messeBeschwerdeEinreichen(ProceedingJoinPoint joinPoint) throws Throwable {
        long startZeit = System.nanoTime();

        try {
            Object ergebnis = joinPoint.proceed();
            LOG.info("{} erfolgreich in {} ms",
                joinPoint.getSignature().toShortString(),
                laufzeitInMillis(startZeit));
            return ergebnis;
        } catch (Throwable fehler) {
            LOG.warn("{} fehlgeschlagen nach {} ms: {}",
                joinPoint.getSignature().toShortString(),
                laufzeitInMillis(startZeit),
                fehler.getClass().getSimpleName());
            throw fehler;
        }
    }

    private long laufzeitInMillis(long startZeit) {
        return (System.nanoTime() - startZeit) / 1_000_000;
    }
}
