# Dev
mvn spring-boot:run -Dspring-boot.run.profiles=dev

# Test
mvn spring-boot:run -Dspring-boot.run.profiles=test

# Prod
java -jar target/cmgeotech-0.0.1-SNAPSHOT.jar --spring.profiles.active=prod
