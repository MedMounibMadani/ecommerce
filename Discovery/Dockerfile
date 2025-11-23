FROM bellsoft/liberica-runtime-container:jre-17-stream-musl
LABEL authors="mounib"
WORKDIR /app
EXPOSE 8761
COPY target/*-SNAPSHOT.jar app.jar
CMD ["sh", "-c", "\
  echo 'Waiting for config service...' && \
  until nc -z config 8888; do sleep 2; done && \
  echo 'Starting Discovery...' && \
  java -jar app.jar"]

