package fr.miage.m1.oil_demo;

import fr.miage.m1.oil_demo.model.User;
import fr.miage.m1.oil_demo.repositories.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class OilDemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(OilDemoApplication.class, args);
    }

    @Bean
    CommandLineRunner commandLineRunner(UserRepository userRepository)
    {
        return args -> {
            User user1 = User.builder()
                    .firstName("Alice")
                    .lastName("Dupont")
                    .email("a.d@unica.fr")
                    .build();
            userRepository.save(user1);

            User user2 = User.builder()
                    .firstName("Bob")
                    .lastName("Marley")
                    .email("b.m@unica.fr")
                    .build();
            userRepository.save(user2);
        };
    }
}
