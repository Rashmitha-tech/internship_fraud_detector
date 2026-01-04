Quick start (development):

1. Start MySQL using Docker Compose:

   docker compose up -d

   This will start a MySQL 8 container with database `internshipdb` and root password `0806` (matches `src/main/resources/application.properties`).

2. Ensure JDK 21 is installed and set JAVA_HOME or use the full path:

   Windows PowerShell example:
   $Env:JAVA_HOME = 'C:\Users\admin\.jdk\jdk-21.0.8'

3. Run the application (using H2 in-memory DB for quick start):

   .\\mvnw -Dspring-boot.run.profiles=dev spring-boot:run

   (Or set `spring.profiles.active=dev` in your environment or command line.)

4. Open the browser and visit:

   - http://localhost:8080/login.html (UI)
   - http://localhost:8080/api/page/home (API smoke test)

Notes:
- The application is configured to use MySQL at jdbc:mysql://localhost:3306/internshipdb per `application.properties`.
- If you prefer to use an in-memory DB for quick testing, ask and I can add an H2 profile.
