FROM bellsoft/liberica-runtime-container:jre-17-stream-musl
LABEL authors="mounib"
WORKDIR /app
EXPOSE 8888
COPY target/*-SNAPSHOT.jar app.jar
CMD ["java", "-jar", "app.jar"]
