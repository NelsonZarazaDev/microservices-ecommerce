# -------------------------------- ETAPA 1: BUILD (LA CONSTRUICCION) -------------------
FROM maven:4.0.0-rc-5-amazoncorretto-25 AS builder
# Creamos un eapcio de trabajo creamos una carpeta app y entramos
WORKDIR /app
# Le indicamos que copia la info desde nuestra pc al contenedor
# primer punto el pc segundo el contenedor
COPY . .
# Ejecuta el comando solo para construir, invoica a apache, elimina archivos compilados, compila el codigo fuente
# y lo distribuye dentro de la carpeta target, y por ultimo le indica que no ejecute las pruebas unitarias
RUN mvn clean package -DskipTests


# -------------------------------- ETAPA 2: RUNTIME (EL PRODUCTO FINAL) -------------------
FROM eclipse-temurin:25-jre-alpine
WORKDIR /app
COPY --from=builder /app/target/*.jar product.jar
EXPOSE 8080
ENTRYPOINT ["java","-jar","product.jar"]