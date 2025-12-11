package org.enset;

import org.enset.entities.Customer;
import org.enset.repository.CustomerRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class CustomerServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(CustomerServiceApplication.class, args);
    }
    //@Bean
    CommandLineRunner start(CustomerRepository repository) {
        return args -> {
            repository.save(new Customer(null,"Hassan", "hassan@gmail.com"));
            repository.save(new Customer(null,"Hamid", "hamid@gmail.com"));
            repository.save(new Customer(null,"Yasmine", "yasmin@gmail.com"));

        };
    }


}
