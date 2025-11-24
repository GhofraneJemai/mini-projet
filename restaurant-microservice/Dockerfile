#Start with a base image containing Java runtime
FROM eclipse-temurin:21-jdk
#Information around who maintains the image
LABEL "org.opencontainers.image.authors"="ghofrane.com"
# Add the application's jar to the image
COPY target/restaurant-microservice-0.0.1-SNAPSHOT.jar restaurant-microservice-0.0.1-SNAPSHOT.jar
# execute the application
ENTRYPOINT ["java", "-jar", "restaurant-microservice-0.0.1-SNAPSHOT.jar"]