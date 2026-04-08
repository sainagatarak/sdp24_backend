package com.careerguidance.service;

import com.careerguidance.dto.ProfileRequest;
import com.careerguidance.entity.Profile;
import com.careerguidance.entity.User;
import com.careerguidance.repository.ProfileRepository;
import com.careerguidance.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProfileService {

    @Autowired
    private ProfileRepository profileRepository;

    @Autowired
    private UserRepository userRepository;

    // ── Create or Update Profile ──────────────────────────────────────────────
    public Profile saveOrUpdate(ProfileRequest request) {
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found with id: " + request.getUserId()));

        // Fetch existing profile or start fresh
        Profile profile = profileRepository.findByUserId(request.getUserId())
                .orElse(new Profile());

        profile.setUser(user);
        profile.setEducation(request.getEducation());
        profile.setSkills(request.getSkills());
        profile.setInterests(request.getInterests());

        return profileRepository.save(profile);
    }

    // ── Get Profile by User ID ────────────────────────────────────────────────
    public Profile getByUserId(Long userId) {
        return profileRepository.findByUserId(userId).orElse(null);
    }
}
