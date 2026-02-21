package com.example.Dto;



public class CompanyDto {

    private Long id;
    private String name;
    private String address;
    private String location;
    private String email;

    public CompanyDto() {}

    public CompanyDto(Long id, String name, String address,
                      String location, String email) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.location = location;
        this.email = email;
    }

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}