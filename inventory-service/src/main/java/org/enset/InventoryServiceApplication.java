package org.enset;

import org.enset.entities.Product;
import org.enset.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class InventoryServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(InventoryServiceApplication.class, args);
    }
//    @Bean

    CommandLineRunner start(ProductRepository repository) {
        return args -> {
            repository.save(new Product(null,"imprimante",4600,5));
            repository.save(new Product(null,"ordinateur",4600,5));
            repository.save(new Product(null,"scannermprimante",4600,5));

        };
    }

}
