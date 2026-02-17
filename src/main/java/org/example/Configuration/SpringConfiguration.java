package org.example.Configuration;

import org.example.Service.ServiceImplementation;
import org.example.UserInterface.userInterface;
import org.example.dao.Phonedao;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SpringConfiguration {

    @Bean
    public Phonedao pho() {
        return new Phonedao();
    }

    @Bean
    public ServiceImplementation serviceImplementation(Phonedao p) {
        return new ServiceImplementation(p);
    }

    @Bean
    public userInterface userInterface(ServiceImplementation service) {
        return new userInterface(service);
    }
}
