FROM harbor.crpt.tech/devops/maven-openjdk17-docker:latest as build
ENV HOME=/usr/app
RUN mkdir -p $HOME


COPY src $HOME/src
COPY pom.xml $HOME
RUN mvn -f $HOME/pom.xml clean package

FROM harbor.crpt.tech/ci/openjdk:17.0.5-slim-buster
COPY --from=build /usr/app/target/TasksInDurka-1.0-SNAPSHOT.jar /app/runner.jar
COPY --from=build /usr/app/src/main/resources/logs/logs.txt /app/logs.txt
COPY --from=build /usr/app/src/main/resources/kubeconfigs/kubeconfig.yaml /app/kubeconfig.yaml
ENTRYPOINT java -jar /app/runner.jar

