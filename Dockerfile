FROM openjdk:22-jdk
ADD target/docker-student.jar docker-student.jar
ENTRYPOINT ["java", "-jar", "/docker-student.jar"]
