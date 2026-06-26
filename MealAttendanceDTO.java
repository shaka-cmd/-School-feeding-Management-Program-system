package com.example.School_feeding_managment_system.DTO;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public class MealAttendanceDTO {
    private Long id;
    private Long distributionId;
    private LocalDate distributionDate;
    private String mealType;
    private Integer round;
    private String status;
    private LocalTime takenAt;
    private List<FoodItemDTO> foods;
    private Boolean canNotify;

    // New fields for better tracking
    private String mealTimeStatus; // "UPCOMING", "ONGOING", "COMPLETED", "MISSED"
    private List<Integer> allRounds; // All available rounds for this meal
    private List<Integer> takenRounds; // Rounds the student took
    private List<Integer> registeredRounds; // Rounds the student is registered for but hasn't taken yet (CRITICAL MISSING FIELD!)
    private List<Integer> missedRounds; // Rounds the student missed

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getDistributionId() { return distributionId; }
    public void setDistributionId(Long distributionId) { this.distributionId = distributionId; }

    public LocalDate getDistributionDate() { return distributionDate; }
    public void setDistributionDate(LocalDate distributionDate) { this.distributionDate = distributionDate; }

    public String getMealType() { return mealType; }
    public void setMealType(String mealType) { this.mealType = mealType; }

    public Integer getRound() { return round; }
    public void setRound(Integer round) { this.round = round; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalTime getTakenAt() { return takenAt; }
    public void setTakenAt(LocalTime takenAt) { this.takenAt = takenAt; }

    public List<FoodItemDTO> getFoods() { return foods; }
    public void setFoods(List<FoodItemDTO> foods) { this.foods = foods; }

    public Boolean getCanNotify() { return canNotify; }
    public void setCanNotify(Boolean canNotify) { this.canNotify = canNotify; }

    public String getMealTimeStatus() { return mealTimeStatus; }
    public void setMealTimeStatus(String mealTimeStatus) { this.mealTimeStatus = mealTimeStatus; }

    public List<Integer> getAllRounds() { return allRounds; }
    public void setAllRounds(List<Integer> allRounds) { this.allRounds = allRounds; }

    public List<Integer> getTakenRounds() { return takenRounds; }
    public void setTakenRounds(List<Integer> takenRounds) { this.takenRounds = takenRounds; }

    // ADD THIS MISSING GETTER AND SETTER
    public List<Integer> getRegisteredRounds() { return registeredRounds; }
    public void setRegisteredRounds(List<Integer> registeredRounds) { this.registeredRounds = registeredRounds; }

    public List<Integer> getMissedRounds() { return missedRounds; }
    public void setMissedRounds(List<Integer> missedRounds) { this.missedRounds = missedRounds; }
}