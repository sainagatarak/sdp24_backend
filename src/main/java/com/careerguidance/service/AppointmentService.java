package com.careerguidance.service;

import com.careerguidance.dto.AppointmentRequest;
import com.careerguidance.entity.Appointment;
import com.careerguidance.entity.Counselor;
import com.careerguidance.entity.User;
import com.careerguidance.repository.AppointmentRepository;
import com.careerguidance.repository.CounselorRepository;
import com.careerguidance.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class AppointmentService {

    @Autowired
    private AppointmentRepository appointmentRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CounselorRepository counselorRepository;

    public Appointment bookAppointment(AppointmentRequest request) {
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));
        Counselor counselor = counselorRepository.findById(request.getCounselorId())
                .orElseThrow(() -> new RuntimeException("Counselor not found"));

        Appointment appointment = new Appointment();
        appointment.setUser(user);
        appointment.setCounselor(counselor);
        appointment.setAppointmentDate(LocalDate.parse(request.getDate()));
        appointment.setAppointmentTime(request.getTime());
        appointment.setTopic(request.getTopic());
        appointment.setStatus(Appointment.Status.PENDING);

        return appointmentRepository.save(appointment);
    }

    public List<Appointment> getAllAppointments() {
        return appointmentRepository.findAll();
    }

    public List<Appointment> getAppointmentsByUser(Long userId) {
        return appointmentRepository.findByUserId(userId);
    }

    public List<Appointment> getAppointmentsByCounselor(Long counselorId) {
        return appointmentRepository.findByCounselorId(counselorId);
    }

    public List<Appointment> getAppointmentsForCounselorUser(Long userId) {
        Counselor counselor = counselorRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("Counselor profile not found"));
        return appointmentRepository.findByCounselorId(counselor.getId());
    }

    public List<Appointment> getAppointmentsForMediation() {
        return appointmentRepository.findByStatus(Appointment.Status.ACCEPTED);
    }

    public Appointment acceptAppointment(Long id) {
        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Appointment not found"));
        
        if (appointment.getStatus() != Appointment.Status.PENDING) {
            throw new RuntimeException("Only pending appointments can be accepted");
        }
        
        appointment.setStatus(Appointment.Status.ACCEPTED);
        return appointmentRepository.save(appointment);
    }

    public Appointment mediateAppointment(Long id, String link) {
        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Appointment not found"));
        
        if (appointment.getStatus() != Appointment.Status.ACCEPTED) {
            throw new RuntimeException("Only accepted appointments can be mediated");
        }
        
        appointment.setMeetingLink(link);
        appointment.setStatus(Appointment.Status.CONFIRMED);
        return appointmentRepository.save(appointment);
    }
}
