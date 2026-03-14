package com.example.oauth2googledemo;

import com.example.oauth2googledemo.model.User;
import com.example.oauth2googledemo.repository.UserRepository;
import io.github.cdimascio.dotenv.Dotenv;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class OAuth2GoogleDemoApplication {
    
    public static void main(String[] args) {
        // Load environment variables from .env file
        Dotenv dotenv = Dotenv.configure().ignoreIfMissing().load();
        dotenv.entries().forEach(entry -> System.setProperty(entry.getKey(), entry.getValue()));
        
        SpringApplication.run(OAuth2GoogleDemoApplication.class, args);
    }
    
    @Bean
    public CommandLineRunner loadData(UserRepository userRepository) {
        return args -> {
            // This method can be used to initialize data if needed
            System.out.println("OAuth2 Google Demo Application Started!");
            System.out.println("Access the application at: http://localhost:8081");
            System.out.println("Google OAuth2 login will be available at: http://localhost:8081/oauth2/authorization/google");
        };
    }
}
