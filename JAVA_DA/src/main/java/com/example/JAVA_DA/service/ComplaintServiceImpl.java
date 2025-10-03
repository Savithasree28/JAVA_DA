package com.example.JAVA_DA.service;


import com.example.JAVA_DA.model.Complaint;
import com.example.JAVA_DA.repository.ComplaintRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.YearMonth;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
public class ComplaintServiceImpl implements ComplaintService {

    @Autowired
    private ComplaintRepository complaintRepository;

    @Override
    public void saveComplaint(Complaint complaint) {
        complaintRepository.save(complaint);
    }

    @Override
    public List<Complaint> getAllComplaints() {
        return complaintRepository.findAll();
    }

    @Override
    public double getAverageComplaintsPerDay() {
        long totalComplaints = complaintRepository.count();
        if (totalComplaints == 0) return 0;

        LocalDate firstDate = complaintRepository.findAll()
                .stream()
                .map(c -> c.getCreatedAt().toLocalDate())
                .min(LocalDate::compareTo)
                .orElse(LocalDate.now());

        long days = java.time.temporal.ChronoUnit.DAYS.between(firstDate, LocalDate.now()) + 1;
        return (double) totalComplaints / days;
    }

    @Override
    public double getAverageComplaintsPerMonth() {
        long totalComplaints = complaintRepository.count();
        if (totalComplaints == 0) return 0;

        LocalDate firstDate = complaintRepository.findAll()
                .stream()
                .map(c -> c.getCreatedAt().toLocalDate())
                .min(LocalDate::compareTo)
                .orElse(LocalDate.now());

        YearMonth startMonth = YearMonth.from(firstDate);
        YearMonth currentMonth = YearMonth.from(LocalDate.now());

        long months = startMonth.until(currentMonth, ChronoUnit.MONTHS) + 1;

        return (double) totalComplaints / months;
    }
}
