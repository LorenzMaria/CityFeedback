package de.CityFeedbackSystem.beschwerdemanagement.infrastructure.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

// Technischer Querschnittsaspekt: Protokolliert Aufrufe und Fehler von Application-Service-Methoden.
@Aspect
@Component
public class BeschwerdeServiceLoggingAspect {

    private static final Logger LOG =
            LoggerFactory.getLogger(BeschwerdeServiceLoggingAspect.class);

    @Around(
            "execution(public * de.CityFeedbackSystem.beschwerdemanagement.application.services..*(..))"
                    + " && !execution(* de.CityFeedbackSystem.beschwerdemanagement.application.services."
                    + "BeschwerdeService.beschwerdeEinreichen(..))"
    )
    public Object protokolliereServiceAufruf(
            ProceedingJoinPoint joinPoint) throws Throwable {

        String methode = joinPoint.getSignature().toShortString();
        LOG.info("Service-Methode gestartet: {}", methode);

        try {
            Object ergebnis = joinPoint.proceed();
            LOG.info("Service-Methode erfolgreich beendet: {}", methode);
            return ergebnis;

        } catch (Throwable fehler) {
            LOG.warn("Fehler während der Service-Ausführung von {}: {}",
                    methode,
                    fehler.getClass().getSimpleName());
            throw fehler;
        }
    }
}
