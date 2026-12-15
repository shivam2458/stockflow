package com.stockflow.config;

import com.stockflow.entity.User;
import com.stockflow.entity.Store;
import com.stockflow.enums.Role;
import com.stockflow.repository.UserRepository;
import com.stockflow.repository.StoreRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@Profile("demo")
public class DemoDataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final StoreRepository storeRepository;
    private final PasswordEncoder passwordEncoder;

    public DemoDataInitializer(
            UserRepository userRepository,
            StoreRepository storeRepository,
            PasswordEncoder passwordEncoder) {

        this.userRepository = userRepository;
        this.storeRepository = storeRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional
    public void run(String... args) {

        String password = System.getenv("DEMO_PASSWORD");

        if (password == null || password.length() < 12 ||
                password.getBytes(java.nio.charset.StandardCharsets.UTF_8).length > 72) {
            throw new IllegalStateException(
                    "Configure a valid DEMO_PASSWORD");
        }

        Store downtown = storeRepository.findAll()
                .stream()
                .filter(store ->
                    "Downtown Store".equals(store.getName()))
                .findFirst()
                .orElseThrow(() ->
                    new IllegalStateException(
                        "Downtown Store not found"));

        createUser(
                "admin@stockflow.demo",
                password,
                Role.ADMIN,
                null);

        createUser(
                "manager@stockflow.demo",
                password,
                Role.MANAGER,
                downtown);

        createUser(
                "employee@stockflow.demo",
                password,
                Role.EMPLOYEE,
                downtown);

        System.out.println("StockFlow demo accounts initialized.");
    }

    private void createUser(
            String email,
            String password,
            Role role,
            Store store) {

        if (userRepository.existsByEmail(email)) {
            return;
        }

        User user = new User(
                email,
                passwordEncoder.encode(password),
                role);
        user.setActive(true);

        if (store != null) {
            user.assignStore(store);
        }

        userRepository.save(user);
    }
}
