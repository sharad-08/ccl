# Java App Engine
Use JDK 17, Eclipse, and the lab's App Engine Standard Maven template that supports javax.servlet. Import the template into Eclipse, then copy the files under src into it. Keep its pom.xml and WEB-INF configuration, with java17 as the runtime and index.html as the welcome page.
Run `mvn appengine:run` from the template folder. Open http://localhost:8080/hello and check for Hello App Engine!
For optional deployment, select your configured App Engine project and run `mvn clean package appengine:deploy` from the template folder.
