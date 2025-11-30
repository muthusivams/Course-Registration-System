FROM eclipse-temurin:17
COPY ./Course-Registration-System/target/Course-Registration-System-0.0.1-SNAPSHOT.jar course-registration.jar
ENTRYPOINT ["java","-jar","/course-registration.jar"]