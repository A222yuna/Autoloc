# Image de base : JRE Java 21 (sans compilateur), version Alpine très légère
FROM eclipse-temurin:21-jre-alpine

# Métadonnées de l'image
LABEL maintainer="yomen222" description="Backend Spring Boot Autoloc"

# Sécurité : création d'un utilisateur système sans privilèges (au lieu de root)
RUN addgroup -S spring && adduser -S spring -G spring

# Dossier de travail à l'intérieur du conteneur
WORKDIR /app

# Copie du livrable produit par "mvn package" (dans target/) sous le nom app.jar
COPY target/*.jar app.jar

# Toutes les commandes suivantes, et l'application, tournent sous cet utilisateur
USER spring

# Documente le port écouté par Spring Boot dans le conteneur
EXPOSE 8080

# Commande lancée au démarrage du conteneur
ENTRYPOINT ["java", "-jar", "app.jar"]
