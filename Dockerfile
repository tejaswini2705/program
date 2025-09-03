FROM eclipse-temurin:17
COPY target/programapp.jar programapp.jar
CMD [ "java","-jar","programapp.jar" ]