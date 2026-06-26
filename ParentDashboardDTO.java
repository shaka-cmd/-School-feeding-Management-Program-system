package com.example.School_feeding_managment_system.DTO;

import java.util.List;

public class ParentDashboardDTO {
    private Long id;
    private String firstName;
    private String lastName;
    private String fullName;
    private String email;
    private String phoneNumber;
    private String address;
    private Integer age;
    private byte[] photo;
    private List<ChildInfoDTO> children;
    private DashboardStatsDTO stats;

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }

    public byte[] getPhoto() { return photo; }
    public void setPhoto(byte[] photo) { this.photo = photo; }

    public List<ChildInfoDTO> getChildren() { return children; }
    public void setChildren(List<ChildInfoDTO> children) { this.children = children; }

    public DashboardStatsDTO getStats() { return stats; }
    public void setStats(DashboardStatsDTO stats) { this.stats = stats; }
}