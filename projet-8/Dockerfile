# Prendre une image officielle avec Java 17
FROM eclipse-temurin:17-jdk-alpine

# Créer un dossier dans le conteneur
WORKDIR /app

# Copier le fichier jar construit par Maven
COPY target/*.jar app.jar

# Lancer le programme
CMD ["java", "-jar", "app.jar"]
