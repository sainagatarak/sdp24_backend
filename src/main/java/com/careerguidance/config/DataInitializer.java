package com.careerguidance.config;

import com.careerguidance.entity.Counselor;
import com.careerguidance.entity.User;
import com.careerguidance.repository.CounselorRepository;
import com.careerguidance.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

/**
 * Seeds the database with an Admin user and sample Counselors on application startup.
 * Runs only when those records do not already exist (safe to run on every restart).
 */
@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CounselorRepository counselorRepository;

    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    @Override
    public void run(String... args) throws Exception {

        // ── 1. Seed Admin Account ─────────────────────────────────────────────
        if (!userRepository.existsByEmail("admin@careerguidance.com")) {
            User admin = new User();
            admin.setName("Admin");
            admin.setEmail("admin@careerguidance.com");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setRole(User.Role.ADMIN);
            userRepository.save(admin);
            System.out.println("✅ Admin created → admin@careerguidance.com / admin123");
        }

        // ── 2. Seed Counselors ────────────────────────────────────────────────
        // Each entry: { name, email, specialization, bio, experienceYears }
        String[][] counselorData = {
            {
                "Dr. Sarah Johnson",
                "sarah.johnson@careerguidance.com",
                "Technology & Software Engineering",
                "Dr. Sarah Johnson has 10+ years of experience mentoring students into top tech companies. Former software engineer at Google.",
                "10"
            },
            {
                "Prof. Michael Chen",
                "michael.chen@careerguidance.com",
                "Data Science & AI",
                "Prof. Michael specialises in machine learning and data analytics career pathways. Published researcher with industry connections.",
                "8"
            },
            {
                "Ms. Priya Sharma",
                "priya.sharma@careerguidance.com",
                "Business & Entrepreneurship",
                "Priya helps aspiring entrepreneurs plan their startup journey. MBA from IIM, founded 2 successful companies.",
                "7"
            },
            {
                "Dr. James Wilson",
                "james.wilson@careerguidance.com",
                "Healthcare & Medicine",
                "Dr. James guides students toward medical and health professions with clarity and precision. 12+ years in career counseling.",
                "12"
            },
            {
                "Ms. Ananya Iyer",
                "ananya.iyer@careerguidance.com",
                "Design & Creative Arts",
                "Ananya is a UX design lead who helps creative students find their footing in the design industry.",
                "6"
            }
        };

        for (String[] data : counselorData) {
            if (!userRepository.existsByEmail(data[1])) {
                // Create user account for counselor
                User user = new User();
                user.setName(data[0]);
                user.setEmail(data[1]);
                user.setPassword(passwordEncoder.encode("counselor123"));
                user.setRole(User.Role.COUNSELOR);
                User savedUser = userRepository.save(user);

                // Create counselor profile
                Counselor counselor = new Counselor();
                counselor.setUser(savedUser);
                counselor.setSpecialization(data[2]);
                counselor.setBio(data[3]);
                counselor.setExperienceYears(Integer.parseInt(data[4]));
                counselorRepository.save(counselor);
            }
        }

        System.out.println("✅ Seed data initialized successfully!");
    }
}
