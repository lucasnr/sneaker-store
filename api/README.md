# Sneaker Store API

Spring Boot (4.1.0) REST API for the Sneaker Store project, built with Java 21 and Maven.

## Prerequisites

* Java 21 (JDK)
* No local Maven installation is required — this project ships the Maven Wrapper (`mvnw`).

## Maven Wrapper (`mvnw`)

`mvnw` (and `mvnw.cmd` for Windows) is the Maven Wrapper script. It downloads and runs the exact
Maven version pinned in `.mvn/wrapper/maven-wrapper.properties` for this project, so you don't need
Maven installed globally and everyone (and CI) builds with the same Maven version.

Use it exactly like the `mvn` command, just prefixed with `./`:

```bash
# run the app
./mvnw spring-boot:run

# build the project (compiles, runs tests, packages a jar)
./mvnw clean install

# run tests only
./mvnw test

# package without running tests
./mvnw clean package -DskipTests
```

On Windows (cmd/PowerShell), use `mvnw.cmd` instead of `./mvnw`.

## Running the app

```bash
./mvnw spring-boot:run
```

The API starts on `http://localhost:8080` by default.

## Building a jar

```bash
./mvnw clean package
java -jar target/api-0.0.1-SNAPSHOT.jar
```

## Reference

* [Official Apache Maven documentation](https://maven.apache.org/guides/index.html)
* [Spring Boot Maven Plugin Reference Guide](https://docs.spring.io/spring-boot/4.1.0/maven-plugin)
* [Spring Web](https://docs.spring.io/spring-boot/4.1.0/reference/web/servlet.html)
