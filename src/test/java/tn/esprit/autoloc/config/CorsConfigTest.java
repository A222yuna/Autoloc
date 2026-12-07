package tn.esprit.autoloc.config;

import org.junit.jupiter.api.Test;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Tests unitaires de CorsConfig : seul le frontend Angular est autorisé sur /api/**. */
class CorsConfigTest {

    /** Sous-classe de test pour lire la configuration enregistrée (méthode protected). */
    private static class CorsRegistryDeTest extends CorsRegistry {
        Map<String, CorsConfiguration> configurations() {
            return getCorsConfigurations();
        }
    }

    @Test
    void addCorsMappingsAutoriseUniquementLeFrontendAngular() {
        CorsRegistryDeTest registry = new CorsRegistryDeTest();

        new CorsConfig().addCorsMappings(registry);

        CorsConfiguration configuration = registry.configurations().get("/api/**");
        assertNotNull(configuration);
        List<String> origines = configuration.getAllowedOrigins();
        assertNotNull(origines);
        assertEquals(2, origines.size());
        assertTrue(origines.contains("http://192.168.33.10:4200"));
        List<String> methodes = configuration.getAllowedMethods();
        assertNotNull(methodes);
        assertTrue(methodes.contains("DELETE"));
    }
}
