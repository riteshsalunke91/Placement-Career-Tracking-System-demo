package com.example.Controller;





import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.Model.Job;
import com.example.Service.CompanyService;
import com.example.Service.JobService;


@Controller
@RequestMapping("/jobs")
public class JobController {

    private final JobService jobService;
    private final CompanyService companyService;

    public JobController(JobService jobService,
                         CompanyService companyService) {
        this.jobService = jobService;
        this.companyService = companyService;
    }

    // View all jobs
    @GetMapping
    public String viewJobs(Model model) {
        model.addAttribute("jobs", jobService.getAllJobs());
        model.addAttribute("companies", companyService.getAllCompanies());
        model.addAttribute("job", new Job());
        return "jobs"; // jobs.jsp
    }

    // Save job
    @PostMapping("/save")
    public String saveJob(@ModelAttribute Job job,
                          @RequestParam Long companyId) {
        jobService.postJob(job, companyId);
        return "redirect:/jobs";
    }

    // Search jobs by skill
    @GetMapping("/search")
    public String searchJobs(@RequestParam String skill,
                             Model model) {
        model.addAttribute("jobs",
                jobService.findJobsBySkill(skill));
        model.addAttribute("companies", companyService.getAllCompanies());
        model.addAttribute("job", new Job());
        return "jobs";
    }

    // Delete job
    @GetMapping("/delete/{id}")
    public String deleteJob(@PathVariable Long id) {
        jobService.deleteJob(id);
        return "redirect:/jobs";
    }
}