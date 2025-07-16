// HelloWorldLog.java
package com.example.loggingdemo;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class HelloWorldLog {

    private static final Logger logger = LoggerFactory.getLogger(HelloWorldLog.class);

    public static void main(String[] args) {
        SpringApplication.run(HelloWorldLog.class, args);
    }

    /**
     * This method handles GET requests to the root URL (e.g., http://localhost:8042/).
     * It logs a message and returns a response to the browser.
     * @return A confirmation message for the browser.
     */
    @GetMapping("/")
    public String logMessage() {
        // This message will be logged every time the URL is accessed.
        logger.info("Hello World");
        return "Log message sent! Check the logs/spring-boot-logger.log file. Refresh this page to log another message.";
    }
}
