# Image de base : JRE Java 21 (sans compilateur), version Alpine très légère
FROM eclipse-temurin:21-jre-alpine

# Dossier de travail à l'intérieur du conteneur
WORKDIR /app

# Copie du livrable produit par "mvn package" (dans target/) sous le nom app.jar
COPY target/*.jar app.jar

# Documente le port écouté par Spring Boot dans le conteneur
EXPOSE 8080

# Commande lancée au démarrage du conteneur
ENTRYPOINT ["java", "-jar", "app.jar"]
