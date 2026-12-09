package tn.esprit.autoloc.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class CorsConfig implements WebMvcConfigurer {

    // Sécurité (SonarQube java:S1313) : aucune adresse IP écrite en dur dans le code.
    // Les origines autorisées sont lues dans application.properties (app.cors.allowed-origins).
    private final String[] allowedOrigins;

    public CorsConfig(@Value("${app.cors.allowed-origins:http://localhost:4200}") String[] allowedOrigins) {
        this.allowedOrigins = allowedOrigins.clone();
    }

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/api/**")
                .allowedOrigins(allowedOrigins)
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                // Sécurité : uniquement les en-têtes réellement utilisés par le frontend (au lieu de "*")
                .allowedHeaders("Content-Type", "Accept");
    }
}
