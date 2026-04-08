package com.careerguidance.controller;

import com.careerguidance.dto.ProfileRequest;
import com.careerguidance.entity.Profile;
import com.careerguidance.service.ProfileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/profile")
@CrossOrigin(origins = "http://localhost:5173")
public class ProfileController {

    @Autowired
    private ProfileService profileService;

    @PostMapping
    public ResponseEntity<?> saveOrUpdate(@RequestBody ProfileRequest request) {
        try {
            Profile profile = profileService.saveOrUpdate(request);
            return ResponseEntity.ok(profile);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/{userId}")
    public ResponseEntity<Profile> getByUserId(@PathVariable Long userId) {
        Profile profile = profileService.getByUserId(userId);
        if (profile == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(profile);
    }
}
