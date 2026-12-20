package de.CityFeedbackSystem.beschwerdemanagement.infrastructure;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

// Prüft, dass das Frontend über HTTP eine Beschwerde einreichen kann
@SpringBootTest
@AutoConfigureMockMvc
class BeschwerdeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    @DisplayName("Eine Beschwerde kann über POST /api/beschwerden eingereicht werden")
    void sollteBeschwerdeUeberRestEinreichen() throws Exception {

        // Arrange
        String json = """
            {
              "benutzerId": "11111111-1111-1111-1111-111111111111",
              "beschreibung": "Straßenbeleuchtung funktioniert nicht",
              "kategorie": "INFRASTRUKTUR"
            }
            """;

        // Act & Assert
        mockMvc.perform(post("/api/beschwerden")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.id").exists());
    }
}
