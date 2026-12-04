# ---------- Estágio 1: build (Maven + JDK 21) ----------
FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app

# Copia só o pom primeiro para aproveitar o cache das dependências
COPY pom.xml .
RUN mvn -B -q dependency:go-offline

# Copia o código e gera o .jar (testes pulados: o teste de contexto precisa de banco)
COPY src ./src
RUN mvn -B -q clean package -DskipTests

# ---------- Estágio 2: runtime (só JRE, imagem menor) ----------
FROM eclipse-temurin:21-jre
WORKDIR /app

# Roda como usuário não-root
RUN useradd --system --no-create-home appuser
COPY --from=build /app/target/*.jar app.jar
USER appuser

EXPOSE 8085
ENTRYPOINT ["java", "-jar", "app.jar"]
