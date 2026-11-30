# Experiment 3 — Create a Java Hello World App on Google App Engine

## 3.1 Aim

Create a Java servlet and test its response on a local App Engine development server.

## 3.2 Requirements

JDK 17, Eclipse, Maven, and the lab’s App Engine Standard Maven template with the `javax.servlet` API. Google Cloud CLI and a configured App Engine project are needed for optional deployment.

## 3.3 Theory

Google App Engine is a PaaS that manages the application infrastructure. A servlet handles HTTP requests. Here, `doGet()` responds to `/hello` with plain text.

## 3.4 Procedure

1. Check the JDK with `javac -version` and import the lab Maven template into Eclipse.
2. Copy `src/` into the template. Keep its `pom.xml` and `WEB-INF` files. For the lab template, check that `appengine-web.xml` uses `java17` and `web.xml` sets `index.html` as the welcome page.
3. Run the development server from the template folder and browse to `http://localhost:8080`. Click **The servlet**.

## 3.5 Commands and Source Code

Files: [HelloAppEngine.java](src/main/java/com/pack/HelloAppEngine.java) and [index.html](src/main/webapp/index.html).

```bash
mvn appengine:run
```

Optional deployment from a configured lab project uses `mvn clean package appengine:deploy`.

## 3.6 Expected Output

The home page shows a link to `/hello`. The servlet displays `Hello App Engine!`.

## 3.7 Result

After completing the experiment, record your actual result. Example:

> The Java web application was run locally, and the servlet returned the expected message.

## 3.8 Precautions

Match the Java runtime and servlet API to the lab template. Keep port 8080 free for local testing.
