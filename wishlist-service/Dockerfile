FROM openjdk:17

ADD ./target/wishlist-service-0.0.1-SNAPSHOT.jar /usr/src/wishlist-service-0.0.1-SNAPSHOT.jar

WORKDIR usr/src

ENTRYPOINT ["java","-jar", "wishlist-service-0.0.1-SNAPSHOT.jar"]