package com.careerguidance;

import com.careerguidance.entity.Counselor;
import com.careerguidance.entity.User;
import com.careerguidance.repository.CounselorRepository;
import com.careerguidance.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DatabaseSeeder implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CounselorRepository counselorRepository;

    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    @Override
    public void run(String... args) throws Exception {
        // Seed Admin
        if (!userRepository.existsByEmail("admin@example.com")) {
            User admin = new User();
            admin.setName("System Admin");
            admin.setEmail("admin@example.com");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setRole(User.Role.ADMIN);
            admin.setStatus(User.ApprovalStatus.APPROVED);
            userRepository.save(admin);
            System.out.println("Default Admin seeded. (admin@example.com / admin123)");
        }

        // Seed Default Counselor 1
        ensureCounselor("Dr. Sarah Jenkins", "sarah@example.com", "Career Transition", 10, "Helping professionals pivot to tech.", Counselor.AvailabilityStatus.AVAILABLE);

        // Seed Default Counselor 2
        ensureCounselor("David Chen", "david@example.com", "Resume Reviews", 5, "Expert in ATS-friendly resumes and cover letters.", Counselor.AvailabilityStatus.AVAILABLE);
    }

    private void ensureCounselor(String name, String email, String specialization, int exp, String bio, Counselor.AvailabilityStatus status) {
        if (!userRepository.existsByEmail(email)) {
            User cUser = new User();
            cUser.setName(name);
            cUser.setEmail(email);
            cUser.setPassword(passwordEncoder.encode("counselor123"));
            cUser.setRole(User.Role.COUNSELOR);
            cUser.setStatus(User.ApprovalStatus.APPROVED);
            cUser = userRepository.save(cUser);

            Counselor counselor = new Counselor();
            counselor.setUser(cUser);
            counselor.setSpecialization(specialization);
            counselor.setExperienceYears(exp);
            counselor.setBio(bio);
            counselor.setAvailability(status);
            counselorRepository.save(counselor);
            System.out.println("Default Counselor seeded: " + name);
        }
    }
}
