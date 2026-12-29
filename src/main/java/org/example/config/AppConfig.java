package org.example.config;

import java.time.Clock;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.ImportResource;
import org.springframework.context.annotation.PropertySource;

@Configuration
@ImportResource("classpath:applicationContext.xml")   // way 1: XML beans (students and courses)
@ComponentScan("org.example")                         // way 2: @Service, @Repository, @Component
@PropertySource("classpath:application.properties")
public class AppConfig {

    // way 3: @Bean, because Clock is a JDK class and we cannot put @Component on it
    @Bean
    public Clock clock() {
        return Clock.systemDefaultZone();
    }
}
