Quick start (development):

1. Start MySQL using Docker Compose:

   docker compose up -d

   This will start a MySQL 8 container with database `internshipdb` and root password `0806` (matches `src/main/resources/application.properties`).

2. Ensure JDK 21 is installed and set JAVA_HOME or use the full path:

   Windows PowerShell example:
   $Env:JAVA_HOME = 'C:\Users\admin\.jdk\jdk-21.0.8'

3. Quick helpers (scripts):

   - PowerShell (H2 dev):
     ./scripts/run-dev.ps1
     Use `-UseDocker` to start MySQL via Docker Compose first: `./scripts/run-dev.ps1 -UseDocker`

   - Bash (H2 dev):
     ./scripts/run-dev.sh
     Use `--docker` to start MySQL first: `./scripts/run-dev.sh --docker`

   - Run the packaged jar (PowerShell):
     ./scripts/run-jar.ps1 -JavaHome 'C:\Users\admin\.jdk\jdk-21.0.8' -Profile dev

   - Run the packaged jar (Bash):
     ./scripts/run-jar.sh --java-home /path/to/jdk-21 --profile dev

4. Run the application (manual):

   .\\mvnw -Dspring-boot.run.profiles=dev spring-boot:run

   (Or set `spring.profiles.active=dev` in your environment or command line.)

5. Open the browser and visit:

   - http://localhost:8080/login.html (UI)
   - http://localhost:8080/api/page/home (API smoke test)

Notes:
- The application is configured to use MySQL at jdbc:mysql://localhost:3306/internshipdb per `application.properties`.
- If you prefer to use an in-memory DB for quick testing, ask and I can add an H2 profile.
