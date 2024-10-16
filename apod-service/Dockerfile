FROM openjdk:17

ADD ./target/apod-service-0.0.1-SNAPSHOT.jar /usr/src/apod-service-0.0.1-SNAPSHOT.jar

WORKDIR usr/src

ENTRYPOINT ["java","-jar", "apod-service-0.0.1-SNAPSHOT.jar"]