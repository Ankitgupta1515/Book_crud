

FROM openjdk:21-jdk
ADD target/book-crud.jar book-crud.jar
ENTRYPOINT ["java", "-jar", "book-crud.jar"]



