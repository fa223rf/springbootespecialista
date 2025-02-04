#build
FROM maven:3.8.8-amazoncorretto-17-al2023 as build
WORKDIR /build
COPY . .
RUN mvn clean package -DskipTests

#run
FROM openjdk:17.0.2-jdk-slim
WORKDIR /app
COPY --from=build ./build/target/*.jar ./libraryapi.jar
EXPOSE 8080
#atuator
EXPOSE 9090

ENV DS_URL=''
ENV DS_USER=''
ENV DS_PWD=''
ENV GOOGLE_CLIENT_ID='8tbablbgo4ga3ghiiopvb3e1cbv10g5f.apps.googleusercontent.com'
ENV GOOGLE_CLIENT_SECRET=''
ENV SPRING_PROFILES_ACTIVE='default'
ENV TZ='Europe/Lisbon'
ENTRYPOINT java -jar libraryapi.jar

#criar imagem (executar no diretorio do Dockerfile)
#docker build -t cursospring/libraryapi .

#criar e iniciar container da aplicação com base na imagem criada anteriormente. 
#docker run --name libraryapi-prod -e DS_URL=jdbc:postgresql://librarydb:5432/library -e DS_USER=postgres \
#-e DS_PWD=postgres -p 8080:8080 -p 9090:9090 --network library-network cursospring/libraryapi

#NOTA: librarydb é o nome do container que tem a base de dados