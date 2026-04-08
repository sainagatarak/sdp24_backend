package com.careerguidance.service;

import com.careerguidance.entity.Counselor;
import com.careerguidance.repository.CounselorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CounselorService {

    @Autowired
    private CounselorRepository counselorRepository;

    public List<Counselor> getAllCounselors() {
        return counselorRepository.findAll();
    }
}
