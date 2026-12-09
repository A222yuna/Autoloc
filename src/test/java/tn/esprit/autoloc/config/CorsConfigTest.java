package tn.esprit.autoloc.config;

import org.junit.jupiter.api.Test;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Tests unitaires de CorsConfig : seules les origines configurées sont autorisées sur /api/**. */
class CorsConfigTest {

    /** Sous-classe de test pour lire la configuration enregistrée (méthode protected). */
    private static class CorsRegistryDeTest extends CorsRegistry {
        Map<String, CorsConfiguration> configurations() {
            return getCorsConfigurations();
        }
    }

    @Test
    void addCorsMappingsAutoriseUniquementLesOriginesConfigurees() {
        // GIVEN : les origines viennent de la configuration (application.properties)
        String[] origines = {"http://frontend.test:4200", "http://localhost:4200"};
        CorsRegistryDeTest registry = new CorsRegistryDeTest();

        // WHEN
        new CorsConfig(origines).addCorsMappings(registry);

        // THEN
        CorsConfiguration configuration = registry.configurations().get("/api/**");
        assertNotNull(configuration);
        List<String> autorisees = configuration.getAllowedOrigins();
        assertNotNull(autorisees);
        assertEquals(2, autorisees.size());
        assertTrue(autorisees.contains("http://frontend.test:4200"));
        assertTrue(autorisees.contains("http://localhost:4200"));
        List<String> methodes = configuration.getAllowedMethods();
        assertNotNull(methodes);
        assertTrue(methodes.contains("DELETE"));
    }
}
