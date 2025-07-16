## Spring Boot Logging upskilling

This small project is intended to give me an insight into spring boot logging, specifically time based versus rolling, and how to tweak files sizes etc.

- ./src/main/resources/TIME-BASED-logback-spring.xml - Doesn't give any bound to the size of files, and would roll over every single day creating a new daily timestamped archive file, but of indeterminate size (could be massive)
- ./src/main/resources/logback-spring.xml - Does provide some setting to provide both an upper bound to individual file size and to the amount of archived files to retain. This config WOULD allow us to manage disk space but at the expense of losing past logs if traffic increased significantly in the present.

## Getting Started

Compile and Package:
Run the following Maven command. This will compile your code and package it into a runnable JAR file.

> mvn clean package

Run the Application (First Time):
Execute the JAR file using Java.

> java -jar target/logging-demo-1.0.0.jar

After it runs, you will see a new logs directory. Inside, you'll find spring-boot-logger.log.

## Testing in a browser

in your browser hit 

> http://localhost:8042

You should see a message in the browser to indicate success, and should also see logoutput in the console.

You should also see logs appending with each hit, archives being created, but also archives being deleted as the rolling logs work as intneded.

Now, check the logs directory. You will see that spring-boot-logger.log has been archived (renamed with a timestamp), and a new, empty spring-boot-logger.log has been created.

Repeat to Test maxHistory:
Continue making requests via the browser.. After you've run it a few times, you will notice that you only have the main log file and a few archived log files. The oldest log file will be deleted as new ones are created, enforcing the maxHistory rule.