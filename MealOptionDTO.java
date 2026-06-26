package com.example.School_feeding_managment_system.DTO;

import java.time.LocalTime;
import java.util.List;

public class MealOptionDTO {
    private Long id;
    private String mealType;
    private String startDistributionTime;
    private String endDistributionTime;
    private int maxRounds;
    private int registeredRounds;
    private boolean canTakeMore;
    private boolean servingNow;
    private List<FoodItemDTO> foods;

    // Default constructor
    public MealOptionDTO() {}

    // Full constructor with LocalTime parameters
    public MealOptionDTO(Long id, String mealType, LocalTime startTime, LocalTime endTime,
                         int maxRounds, int registeredRounds, boolean canTakeMore,
                         boolean servingNow, List<FoodItemDTO> foods) {
        this.id = id;
        this.mealType = mealType;
        this.startDistributionTime = startTime != null ? startTime.toString() : null;
        this.endDistributionTime = endTime != null ? endTime.toString() : null;
        this.maxRounds = maxRounds;
        this.registeredRounds = registeredRounds;
        this.canTakeMore = canTakeMore;
        this.servingNow = servingNow;
        this.foods = foods;
    }

    // Alternative constructor with String time parameters
    public MealOptionDTO(Long id, String mealType, String startTime, String endTime,
                         int maxRounds, int registeredRounds, boolean canTakeMore,
                         boolean servingNow, List<FoodItemDTO> foods) {
        this.id = id;
        this.mealType = mealType;
        this.startDistributionTime = startTime;
        this.endDistributionTime = endTime;
        this.maxRounds = maxRounds;
        this.registeredRounds = registeredRounds;
        this.canTakeMore = canTakeMore;
        this.servingNow = servingNow;
        this.foods = foods;
    }

    // Getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getMealType() { return mealType; }
    public void setMealType(String mealType) { this.mealType = mealType; }

    public String getStartDistributionTime() { return startDistributionTime; }
    public void setStartDistributionTime(String startDistributionTime) {
        this.startDistributionTime = startDistributionTime;
    }

    public void setStartTime(LocalTime startTime) {
        this.startDistributionTime = startTime != null ? startTime.toString() : null;
    }

    public String getEndDistributionTime() { return endDistributionTime; }
    public void setEndDistributionTime(String endDistributionTime) {
        this.endDistributionTime = endDistributionTime;
    }

    public void setEndTime(LocalTime endTime) {
        this.endDistributionTime = endTime != null ? endTime.toString() : null;
    }

    public int getMaxRounds() { return maxRounds; }
    public void setMaxRounds(int maxRounds) { this.maxRounds = maxRounds; }

    public int getRegisteredRounds() { return registeredRounds; }
    public void setRegisteredRounds(int registeredRounds) { this.registeredRounds = registeredRounds; }

    public boolean isCanTakeMore() { return canTakeMore; }
    public void setCanTakeMore(boolean canTakeMore) { this.canTakeMore = canTakeMore; }

    public boolean isServingNow() { return servingNow; }
    public void setServingNow(boolean servingNow) { this.servingNow = servingNow; }

    public List<FoodItemDTO> getFoods() { return foods; }
    public void setFoods(List<FoodItemDTO> foods) { this.foods = foods; }
}