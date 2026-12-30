package de.CityFeedbackSystem.beschwerdemanagement.infrastructure.aspect;

import de.CityFeedbackSystem.beschwerdemanagement.application.services.AspectTestService;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.system.CapturedOutput;
import org.springframework.boot.test.system.OutputCaptureExtension;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@ExtendWith(OutputCaptureExtension.class)
class BeschwerdeServiceLoggingAspectTest {

    @Autowired
    private AspectTestService aspectTestService;

    @Test
    void sollteServiceAufrufProtokollieren(CapturedOutput output) {

        String ergebnis = aspectTestService.testMethode();

        assertThat(ergebnis).isEqualTo("Test erfolgreich");

        assertThat(output.getOut())
                .contains("Service-Methode gestartet");

        assertThat(output.getOut())
                .contains("Service-Methode erfolgreich beendet");
    }
}