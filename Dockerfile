FROM tomcat:9.0-jdk11-openjdk

# Remove default ROOT application
RUN rm -rf /usr/local/tomcat/webapps/ROOT

# Copy the WAR file to Tomcat webapps directory
COPY InstallService.war /usr/local/tomcat/webapps/InstallService.war

# Expose port 8080
EXPOSE 8080

# Start Tomcat
CMD ["catalina.sh", "run"]

