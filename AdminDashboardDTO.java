package com.example.School_feeding_managment_system.DTO;

import com.example.School_feeding_managment_system.Model.MealPlan;

import java.util.List;

public class AdminDashboardDTO {
    private Long adminId;
    private String staffId;
    private String fullName;
    private String email;
    private String role;
    private String photo;
    private Double totalStockKg;
    private Integer totalInventoryEntries;
    private List<MealPlan> pendingDeliveries;

    public AdminDashboardDTO() {}

    public AdminDashboardDTO(Long adminId, String staffId, String fullName, String email,
                             String role, String photo, Double totalStockKg,
                             Integer totalInventoryEntries, List<MealPlan> pendingDeliveries) {
        this.adminId = adminId;
        this.staffId = staffId;
        this.fullName = fullName;
        this.email = email;
        this.role = role;
        this.photo = photo;
        this.totalStockKg = totalStockKg;
        this.totalInventoryEntries = totalInventoryEntries;
        this.pendingDeliveries = pendingDeliveries;
    }

    // Getters and Setters
    public Long getAdminId() { return adminId; }
    public void setAdminId(Long adminId) { this.adminId = adminId; }
    public String getStaffId() { return staffId; }
    public void setStaffId(String staffId) { this.staffId = staffId; }
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
    public String getPhoto() { return photo; }
    public void setPhoto(String photo) { this.photo = photo; }
    public Double getTotalStockKg() { return totalStockKg; }
    public void setTotalStockKg(Double totalStockKg) { this.totalStockKg = totalStockKg; }
    public Integer getTotalInventoryEntries() { return totalInventoryEntries; }
    public void setTotalInventoryEntries(Integer totalInventoryEntries) { this.totalInventoryEntries = totalInventoryEntries; }
    public List<MealPlan> getPendingDeliveries() { return pendingDeliveries; }
    public void setPendingDeliveries(List<MealPlan> pendingDeliveries) { this.pendingDeliveries = pendingDeliveries; }
}