package com.example.Controller;



import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.Service.ApplicationService;


@Controller
@RequestMapping("/applications")
public class ApplicationController {

    private final ApplicationService applicationService;

    public ApplicationController(ApplicationService applicationService) {
        this.applicationService = applicationService;
    }

    // Apply for job
    @PostMapping("/apply")
    public String apply(@RequestParam Long studentId,
                        @RequestParam Long jobId) {
        applicationService.applyForJob(studentId, jobId);
        return "redirect:/applications/student/" + studentId;
    }

    // View student applications
    @GetMapping("/student/{studentId}")
    public String viewApplications(@PathVariable Long studentId,
                                   Model model) {
        model.addAttribute("applications",
                applicationService.getApplicationsByStudent(studentId));
        return "applications"; // applications.jsp
    }

    // Update application status
    @PostMapping("/updateStatus")
    public String updateStatus(@RequestParam Long applicationId,
                               @RequestParam String status,
                               @RequestParam Long studentId) {
        applicationService.updateStatus(applicationId, status);
        return "redirect:/applications/student/" + studentId;
    }
}