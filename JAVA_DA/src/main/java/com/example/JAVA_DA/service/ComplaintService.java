package com.example.JAVA_DA.service;

import com.example.JAVA_DA.model.Complaint;
import java.util.List;

public interface ComplaintService {
    void saveComplaint(Complaint complaint);
    List<Complaint> getAllComplaints();

    // For statistics
    double getAverageComplaintsPerDay();
    double getAverageComplaintsPerMonth();
}
