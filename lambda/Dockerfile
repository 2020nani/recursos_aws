FROM quay.io/quarkus/quarkus-micro-image:2.0

WORKDIR /work/

COPY target/lib/ /work/lib/
COPY target/*.jar /work/
COPY target/quarkus-app/app/ /work/app/
COPY target/quarkus-app/quarkus/ /work/quarkus/

CMD ["java", "-jar", "/work/quarkus-run.jar"]
