package com.atodirel.helpdesk.config;

import com.atodirel.helpdesk.model.Role;
import com.atodirel.helpdesk.model.User;
import com.atodirel.helpdesk.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import java.util.List;


/**
 * @author atodirel
 * @since 11/30/2026
 */
@Configuration
@Profile("dev")
public class DevDataConfig {

    @Bean
    CommandLineRunner seedUsers(UserRepository userRepository) {
        return args -> {
            if (userRepository.count() > 0) {
                return;
            }
            userRepository.saveAll(List.of(
                    new User("Dev Client", "client@spasalon.local", "not-a-real-hash", Role.CLIENT),
                    new User("Dev Staff", "staff@spasalon.local", "not-a-real-hash", Role.STAFF)
            ));
        };
    }
}
