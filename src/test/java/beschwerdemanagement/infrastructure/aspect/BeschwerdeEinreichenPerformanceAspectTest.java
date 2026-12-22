package beschwerdemanagement.infrastructure.aspect;

import de.CityFeedbackSystem.beschwerdemanagement.infrastructure.aspect.BeschwerdeEinreichenPerformanceAspect;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.Signature;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class BeschwerdeEinreichenPerformanceAspectTest {

    private final BeschwerdeEinreichenPerformanceAspect aspect =
        new BeschwerdeEinreichenPerformanceAspect();

    @Test
    @DisplayName("Der Around-Advice ruft die Zielmethode auf und gibt ihr Ergebnis unverändert zurück")
    void sollteErgebnisDurchreichen() throws Throwable {
        ProceedingJoinPoint joinPoint = mock(ProceedingJoinPoint.class);
        Signature signature = mock(Signature.class);
        Object erwartetesErgebnis = new Object();

        when(joinPoint.getSignature()).thenReturn(signature);
        when(signature.toShortString()).thenReturn("BeschwerdeService.beschwerdeEinreichen(..)");
        when(joinPoint.proceed()).thenReturn(erwartetesErgebnis);

        Object ergebnis = aspect.messeBeschwerdeEinreichen(joinPoint);

        assertThat(ergebnis).isSameAs(erwartetesErgebnis);
        verify(joinPoint).proceed();
    }

    @Test
    @DisplayName("Der Around-Advice protokolliert einen Fehler und reicht ihn unverändert weiter")
    void sollteFehlerWeiterreichen() throws Throwable {
        ProceedingJoinPoint joinPoint = mock(ProceedingJoinPoint.class);
        Signature signature = mock(Signature.class);
        IllegalArgumentException erwarteterFehler = new IllegalArgumentException("Ungültige Beschreibung");

        when(joinPoint.getSignature()).thenReturn(signature);
        when(signature.toShortString()).thenReturn("BeschwerdeService.beschwerdeEinreichen(..)");
        when(joinPoint.proceed()).thenThrow(erwarteterFehler);

        assertThatThrownBy(() -> aspect.messeBeschwerdeEinreichen(joinPoint))
            .isSameAs(erwarteterFehler);
        verify(joinPoint).proceed();
    }
}
