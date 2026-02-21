package com.example.Dto;


public class StudentDto {

    private Long id;
    private String name;
    private String email;
    private String skill;
    private String branch;

    public StudentDto() {}

    public StudentDto(Long id, String name, String email,
                      String skill, String branch) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.skill = skill;
        this.branch = branch;
    }

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getSkill() { return skill; }
    public void setSkill(String skill) { this.skill = skill; }

    public String getBranch() { return branch; }
    public void setBranch(String branch) { this.branch = branch; }
}