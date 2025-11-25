package com.example.gestioncatalogue1111;

import com.example.gestioncatalogue1111.entities.AppRole;
import com.example.gestioncatalogue1111.entities.AppUser;
import com.example.gestioncatalogue1111.entities.Categorie;
import com.example.gestioncatalogue1111.entities.Produit;
import com.example.gestioncatalogue1111.repository.AppRoleRepository;
import com.example.gestioncatalogue1111.repository.AppUserRepository;
import com.example.gestioncatalogue1111.repository.CategorieRepository;
import com.example.gestioncatalogue1111.repository.ProduitRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;
import java.util.UUID;

@SpringBootApplication
public class Gestioncatalogue1111Application {

    private final PasswordEncoder passwordEncoder;

    public Gestioncatalogue1111Application(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }

    @Bean
    CommandLineRunner runner(AppRoleRepository roleRepository, AppUserRepository appUserRepository){
        return args -> {
            if (roleRepository.count() == 0) {
                AppRole appRole1 = AppRole.builder().nom("ADMIN").build();
                AppRole appRole2 = AppRole.builder().nom("USER").build();
                roleRepository.save(appRole1);
                roleRepository.save(appRole2);
            }

            if (appUserRepository.findByUsername("mohamed") == null) {
                AppRole adminRole = roleRepository.findById("ADMIN").orElse(null);
                AppRole userRole = roleRepository.findById("USER").orElse(null);
                if (adminRole != null && userRole != null) {
                    appUserRepository.save(AppUser.builder()
                            .id(UUID.randomUUID().toString())
                            .username("mohamed")
                            .mail("mohamed@gmail.com")
                            .password(passwordEncoder.encode("1234"))
                            .roles((List.of(adminRole, userRole)))
                            .build()
                    );
                }
            }

            if (appUserRepository.findByUsername("ahmed") == null) {
                AppRole adminRole = roleRepository.findById("ADMIN").orElse(null);
                AppRole userRole = roleRepository.findById("USER").orElse(null);
                if (adminRole != null && userRole != null) {
                    appUserRepository.save(AppUser.builder()
                            .id(UUID.randomUUID().toString())
                            .username("ahmed")
                            .mail("ahmed@gmail.com")
                            .password(passwordEncoder.encode("1234"))
                            .roles((List.of(adminRole, userRole)))
                            .build()
                    );
                }
            }
        };
    }
    public static void main(String[] args) {
        SpringApplication.run(Gestioncatalogue1111Application.class, args);
    }

}
