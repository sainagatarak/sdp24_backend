package com.careerguidance.repository;

import com.careerguidance.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
    List<Appointment> findByUserId(Long userId);
    List<Appointment> findByCounselorId(Long counselorId);
    List<Appointment> findByStatus(Appointment.Status status);
}
