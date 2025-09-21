# Imagen con Maven y JDK 21
FROM maven:3.9.6-eclipse-temurin-21 AS build

WORKDIR /app

# Copiar solo el pom.xml primero para cachear dependencias
COPY pom.xml .

# Descargar dependencias
RUN mvn dependency:go-offline -B

# Copiar el resto del código
COPY src ./src

# Compilar la app
RUN mvn clean package -DskipTests

# Imagen final con solo JDK
FROM eclipse-temurin:21-jdk

WORKDIR /app

# Copiar el jar construido
COPY --from=build /app/target/*.jar app.jar

# Ejecutar la aplicación
ENTRYPOINT ["java", "-jar", "app.jar"]
