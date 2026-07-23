package com.hcl.ezpay;
 
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
 
/**
* Main entry point for the EZPay Application.
*
* <p>
* This class is responsible for bootstrapping and launching the
* Spring Boot application.
* </p>
*
* <p>
* The {@code @SpringBootApplication} annotation is a combination of:
* </p>
* <ul>
*     <li>{@code @Configuration} - Marks this class as a source of Spring configuration.</li>
*     <li>{@code @EnableAutoConfiguration} - Enables Spring Boot's auto-configuration mechanism.</li>
*     <li>{@code @ComponentScan} - Scans for Spring components, services, repositories,
*     and controllers in the current package and its sub-packages.</li>
* </ul>
*
* <p>
* When the application starts, Spring Boot automatically creates and
* configures the application context, initializes beans, and starts
* the embedded web server.
* </p>
*
* @author HCL
* @version 1.0
* @since 1.0
*/
@SpringBootApplication
public class EzpayApplication {
 
    /**
     * Main method used to launch the EZPay application.
     *
     * <p>
     * This method delegates to {@link SpringApplication#run(Class, String...)}
     * which starts the Spring Boot application context and embedded server.
     * </p>
     *
     * @param args Command-line arguments passed during application startup
     */
    public static void main(String[] args) {
        SpringApplication.run(EzpayApplication.class, args);
    }
 
}
 