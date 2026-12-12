
package com.hostel.complaint.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.hostel.complaint.entity.Warden;
import com.hostel.complaint.repository.WardenRepository;

@Component
public class WardenDataInitializer implements CommandLineRunner {

    private final WardenRepository wardenRepository;
    private final PasswordEncoder passwordEncoder;

    public WardenDataInitializer(
            WardenRepository wardenRepository,
            PasswordEncoder passwordEncoder) {

        this.wardenRepository = wardenRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {

        createWarden(
            "WARDEN00",
            "Ground Floor Warden",
            "Ground Floor"
        );

        createWarden(
            "WARDEN01",
            "First Floor Warden",
            "First Floor"
        );

        createWarden(
            "WARDEN02",
            "Second Floor Warden",
            "Second Floor"
        );

        System.out.println("Warden accounts initialized successfully!");
    }

    private void createWarden(
            String wardenId,
            String wardenName,
            String floor) {

        Warden warden = wardenRepository
                .findByWardenId(wardenId)
                .orElseGet(Warden::new);

        boolean isNew = warden.getId() == null;

        warden.setWardenId(wardenId);
        warden.setWardenName(wardenName);
        warden.setFloor(floor);
        warden.setRole("WARDEN");

        if (isNew) {
            warden.setPassword(passwordEncoder.encode(wardenId));
        }

        wardenRepository.save(warden);

        System.out.println("Warden initialized: " + wardenId);
    }
}
