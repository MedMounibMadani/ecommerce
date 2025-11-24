FROM bellsoft/liberica-runtime-container:jre-17-stream-musl
LABEL authors="mounib"
WORKDIR /app
EXPOSE 8071
COPY target/*-SNAPSHOT.jar app.jar
CMD ["sh", "-c", "\
  echo 'Waiting for discovery service...' && \
  until nc -z discovery 8761; do sleep 2; done && \
  echo 'Starting Auth Service...' && \
  java -jar app.jar"]
