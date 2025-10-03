package com.example.JAVA_DA.controller;



import com.example.JAVA_DA.model.Complaint;
import com.example.JAVA_DA.service.ComplaintService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class ComplaintController {

    @Autowired
    private ComplaintService complaintService;

    @GetMapping("/")
    public String showComplaintForm(Model model) {
        model.addAttribute("complaint", new Complaint());
        return "complaintForm";
    }

    @PostMapping("/submitComplaint")
    public String submitComplaint(@ModelAttribute Complaint complaint) {
        complaintService.saveComplaint(complaint);
        return "redirect:/complaints";
    }

    @GetMapping("/complaints")
    public String viewComplaints(Model model) {
        List<Complaint> complaints = complaintService.getAllComplaints();
        model.addAttribute("complaints", complaints);

        double avgDay = complaintService.getAverageComplaintsPerDay();
        double avgMonth = complaintService.getAverageComplaintsPerMonth();
        model.addAttribute("avgDay", avgDay);
        model.addAttribute("avgMonth", avgMonth);

        return "complaintsView";
    }
}
