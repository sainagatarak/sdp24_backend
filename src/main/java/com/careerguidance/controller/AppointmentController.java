package com.careerguidance.controller;

import com.careerguidance.dto.AppointmentRequest;
import com.careerguidance.entity.Appointment;
import com.careerguidance.service.AppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/appointments")
@CrossOrigin(origins = "http://localhost:5173")
public class AppointmentController {

    @Autowired
    private AppointmentService appointmentService;

    @PostMapping
    public ResponseEntity<?> bookAppointment(@RequestBody AppointmentRequest request) {
        try {
            Appointment appointment = appointmentService.bookAppointment(request);
            return ResponseEntity.ok(appointment);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping
    public ResponseEntity<List<Appointment>> getAllAppointments() {
        return ResponseEntity.ok(appointmentService.getAllAppointments());
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Appointment>> getAppointmentsByUser(@PathVariable Long userId) {
        return ResponseEntity.ok(appointmentService.getAppointmentsByUser(userId));
    }

    @GetMapping("/counselor/{counselorId}")
    public ResponseEntity<List<Appointment>> getAppointmentsByCounselor(@PathVariable Long counselorId) {
        return ResponseEntity.ok(appointmentService.getAppointmentsByCounselor(counselorId));
    }

    @GetMapping("/counselor/user/{userId}")
    public ResponseEntity<List<Appointment>> getAppointmentsForCounselorUser(@PathVariable Long userId) {
        try {
            return ResponseEntity.ok(appointmentService.getAppointmentsForCounselorUser(userId));
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/admin/mediation")
    public ResponseEntity<List<Appointment>> getAppointmentsForMediation() {
        return ResponseEntity.ok(appointmentService.getAppointmentsForMediation());
    }

    @PutMapping("/{id}/accept")
    public ResponseEntity<?> acceptAppointment(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(appointmentService.acceptAppointment(id));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PutMapping("/{id}/mediate")
    public ResponseEntity<?> mediateAppointment(@PathVariable Long id, @RequestParam String link) {
        try {
            return ResponseEntity.ok(appointmentService.mediateAppointment(id, link));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
