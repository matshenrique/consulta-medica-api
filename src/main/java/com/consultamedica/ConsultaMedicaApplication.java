package com.consultamedica;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Ponto de entrada da aplicação.
 *
 * @SpringBootApplication = @Configuration + @EnableAutoConfiguration + @ComponentScan
 *  - @ComponentScan: procura classes anotadas (@RestController, @Service, @Repository...)
 *    neste pacote e nos subpacotes (por isso ela fica em com.consultamedica).
 *  - @EnableAutoConfiguration: configura sozinho o Tomcat, o JPA, o H2, o Jackson etc.
 */
@SpringBootApplication
public class ConsultaMedicaApplication {

    public static void main(String[] args) {
        SpringApplication.run(ConsultaMedicaApplication.class, args);
    }
}
