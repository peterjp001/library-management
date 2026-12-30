FROM tomcat:9.0-jdk17-temurin
WORKDIR /build
COPY src ./src
RUN cp -R src/main/webapp "$CATALINA_HOME/webapps/biblio" \
 && mkdir -p "$CATALINA_HOME/webapps/biblio/WEB-INF/classes" \
 && javac -encoding UTF-8 \
      -cp "$CATALINA_HOME/lib/*:src/main/webapp/WEB-INF/lib/*" \
      -d "$CATALINA_HOME/webapps/biblio/WEB-INF/classes" \
      $(find src/main/java -name '*.java')
