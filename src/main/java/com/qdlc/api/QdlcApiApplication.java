package com.qdlc.api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main class of the TTRPG Booking App application.
 *
 * <p>This class starts the Spring Boot application and initializes
 * the Spring application context. It is annotated with @SpringBootApplication,
 * which includes @Configuration, @EnableAutoConfiguration, and @ComponentScan.
 * </p>
 *
 * <p>This is the main entry point of the application.</p>
 */
@SpringBootApplication
public class QdlcApiApplication {

  /**
   * Main entry point of the TTRPG Booking App application.
   *
   * <p>Starts the Spring Boot application by launching the Spring context.
   *
   * @param args command-line arguments (passed to SpringApplication)
   */
  public static void main(final String[] args) {
    SpringApplication.run(QdlcApiApplication.class, args);
  }

}
