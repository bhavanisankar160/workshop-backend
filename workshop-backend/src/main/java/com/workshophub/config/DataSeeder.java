package com.workshophub.config;

import com.workshophub.entity.*;
import com.workshophub.repository.*;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(DataSeeder.class);

    private final UserRepository userRepository;
    private final WorkshopRepository workshopRepository;
    private final MaterialRepository materialRepository;
    private final RegistrationRepository registrationRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public void run(String... args) {
        if (userRepository.count() > 0) {
            log.info("Database already seeded. Skipping...");
            return;
        }

        log.info("Seeding database with sample data...");

        // ── Users ──────────────────────────────────────────────
        User admin = userRepository.save(User.builder()
                .name("Admin User")
                .email("admin@workshophub.com")
                .password(passwordEncoder.encode("admin123"))
                .role(User.Role.ADMIN)
                .build());

        User john = userRepository.save(User.builder()
                .name("John Doe")
                .email("john@example.com")
                .password(passwordEncoder.encode("user123"))
                .role(User.Role.USER)
                .build());

        User jane = userRepository.save(User.builder()
                .name("Jane Smith")
                .email("jane@example.com")
                .password(passwordEncoder.encode("user123"))
                .role(User.Role.USER)
                .build());

        // ── Workshops ──────────────────────────────────────────
        Workshop w1 = workshopRepository.save(Workshop.builder()
                .title("Advanced React Patterns and Best Practices")
                .description("Master advanced React patterns including hooks, context, and performance optimization techniques for building scalable applications.")
                .instructor("Sarah Chen")
                .category("Web Development")
                .level(Workshop.Level.Advanced)
                .duration("3 hours")
                .scheduleDate(LocalDate.of(2026, 5, 5))
                .scheduleTime(LocalTime.of(14, 0))
                .maxParticipants(50)
                .currentParticipants(1)
                .status(Workshop.Status.upcoming)
                .imageUrl("https://images.unsplash.com/photo-1633356122544-f134324a6cee?w=800&h=400&fit=crop")
                .build());

        Workshop w2 = workshopRepository.save(Workshop.builder()
                .title("UI/UX Design Fundamentals")
                .description("Learn the core principles of user interface and user experience design, including color theory, typography, and user research.")
                .instructor("Michael Torres")
                .category("Design")
                .level(Workshop.Level.Beginner)
                .duration("2.5 hours")
                .scheduleDate(LocalDate.of(2026, 5, 8))
                .scheduleTime(LocalTime.of(10, 0))
                .maxParticipants(40)
                .currentParticipants(0)
                .status(Workshop.Status.upcoming)
                .imageUrl("https://images.unsplash.com/photo-1561070791-2526d30994b5?w=800&h=400&fit=crop")
                .build());

        Workshop w3 = workshopRepository.save(Workshop.builder()
                .title("Machine Learning with Python")
                .description("Introduction to machine learning concepts using Python, scikit-learn, and TensorFlow for practical applications.")
                .instructor("Dr. Emily Watson")
                .category("Data Science")
                .level(Workshop.Level.Intermediate)
                .duration("4 hours")
                .scheduleDate(LocalDate.of(2026, 5, 12))
                .scheduleTime(LocalTime.of(13, 0))
                .maxParticipants(30)
                .currentParticipants(0)
                .status(Workshop.Status.upcoming)
                .imageUrl("https://images.unsplash.com/photo-1555949963-aa79dcee981c?w=800&h=400&fit=crop")
                .build());

        Workshop w4 = workshopRepository.save(Workshop.builder()
                .title("Agile Project Management Masterclass")
                .description("Comprehensive guide to Agile methodologies, Scrum framework, and effective team collaboration strategies.")
                .instructor("James Rodriguez")
                .category("Business")
                .level(Workshop.Level.Intermediate)
                .duration("3 hours")
                .scheduleDate(LocalDate.of(2026, 4, 28))
                .scheduleTime(LocalTime.of(15, 0))
                .maxParticipants(60)
                .currentParticipants(1)
                .status(Workshop.Status.ongoing)
                .imageUrl("https://images.unsplash.com/photo-1552664730-d307ca884978?w=800&h=400&fit=crop")
                .build());

        Workshop w5 = workshopRepository.save(Workshop.builder()
                .title("Digital Marketing Strategies")
                .description("Learn modern digital marketing techniques including SEO, social media marketing, and content strategy.")
                .instructor("Lisa Anderson")
                .category("Marketing")
                .level(Workshop.Level.Beginner)
                .duration("2 hours")
                .scheduleDate(LocalDate.of(2026, 3, 15))
                .scheduleTime(LocalTime.of(11, 0))
                .maxParticipants(50)
                .currentParticipants(1)
                .status(Workshop.Status.completed)
                .imageUrl("https://images.unsplash.com/photo-1460925895917-afdab827c52f?w=800&h=400&fit=crop")
                .build());

        Workshop w6 = workshopRepository.save(Workshop.builder()
                .title("Cloud Computing with AWS")
                .description("Hands-on workshop covering AWS services, cloud architecture, and deployment strategies for modern applications.")
                .instructor("David Kim")
                .category("Cloud & DevOps")
                .level(Workshop.Level.Advanced)
                .duration("5 hours")
                .scheduleDate(LocalDate.of(2026, 5, 15))
                .scheduleTime(LocalTime.of(9, 0))
                .maxParticipants(25)
                .currentParticipants(0)
                .status(Workshop.Status.upcoming)
                .imageUrl("https://images.unsplash.com/photo-1451187580459-43490279c0fa?w=800&h=400&fit=crop")
                .build());

        // ── Materials ──────────────────────────────────────────
        materialRepository.saveAll(List.of(
                Material.builder().name("React Patterns Slides").type(Material.MaterialType.pdf)
                        .url("#").workshop(w1).build(),
                Material.builder().name("Code Examples Repository").type(Material.MaterialType.link)
                        .url("#").workshop(w1).build(),
                Material.builder().name("ML Introduction Slides").type(Material.MaterialType.pdf)
                        .url("#").workshop(w3).build(),
                Material.builder().name("Digital Marketing Guide").type(Material.MaterialType.pdf)
                        .url("#").workshop(w5).build(),
                Material.builder().name("Session Recording").type(Material.MaterialType.video)
                        .url("#").workshop(w5).build()
        ));

        // ── Registrations ──────────────────────────────────────
        registrationRepository.saveAll(List.of(
                Registration.builder().workshop(w1).user(john)
                        .status(Registration.RegistrationStatus.confirmed).build(),
                Registration.builder().workshop(w4).user(john)
                        .status(Registration.RegistrationStatus.confirmed).build(),
                Registration.builder().workshop(w5).user(john)
                        .status(Registration.RegistrationStatus.confirmed).build(),
                Registration.builder().workshop(w2).user(jane)
                        .status(Registration.RegistrationStatus.confirmed).build()
        ));

        log.info("✅ Database seeded successfully!");
        log.info("   Admin: admin@workshophub.com / admin123");
        log.info("   User:  john@example.com / user123");
    }
}
