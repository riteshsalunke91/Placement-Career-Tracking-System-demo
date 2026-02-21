package com.example.Dto;


public class JobDto {

    private Long id;
    private String title;
    private String requiredSkills;
    private String salary;
    private Long companyId;   // Only ID, not full Company

    public JobDto() {}

    public JobDto(Long id, String title,
                  String requiredSkills,
                  String salary,
                  Long companyId) {
        this.id = id;
        this.title = title;
        this.requiredSkills = requiredSkills;
        this.salary = salary;
        this.companyId = companyId;
    }

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getRequiredSkills() { return requiredSkills; }
    public void setRequiredSkills(String requiredSkills) {
        this.requiredSkills = requiredSkills;
    }

    public String getSalary() { return salary; }
    public void setSalary(String salary) { this.salary = salary; }

    public Long getCompanyId() { return companyId; }
    public void setCompanyId(Long companyId) {
        this.companyId = companyId;
    }
}