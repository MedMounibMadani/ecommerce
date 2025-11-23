FROM bellsoft/liberica-runtime-container:jre-17-stream-musl
LABEL authors="mounib"
WORKDIR /app
EXPOSE 8070
COPY target/*-SNAPSHOT.jar app.jar
CMD ["sh", "-c", "\
  echo 'Waiting for discovery service...' && \
  until nc -z discovery 8761; do sleep 2; done && \
  echo 'Waiting for config service...' && \
  until nc -z config 8888; do sleep 2; done && \
  echo 'Starting Gateway...' && \
  java -jar app.jar"]
