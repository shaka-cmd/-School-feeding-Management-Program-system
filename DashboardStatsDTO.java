package com.example.School_feeding_managment_system.DTO;

public class DashboardStatsDTO {
    private int totalChildren;
    private int mealsTakenToday;
    private int mealsMissedToday;
    private int mealsThisWeek;
    private int notificationsSent;

    // Getters and Setters
    public int getTotalChildren() { return totalChildren; }
    public void setTotalChildren(int totalChildren) { this.totalChildren = totalChildren; }

    public int getMealsTakenToday() { return mealsTakenToday; }
    public void setMealsTakenToday(int mealsTakenToday) { this.mealsTakenToday = mealsTakenToday; }

    public int getMealsMissedToday() { return mealsMissedToday; }
    public void setMealsMissedToday(int mealsMissedToday) { this.mealsMissedToday = mealsMissedToday; }

    public int getMealsThisWeek() { return mealsThisWeek; }
    public void setMealsThisWeek(int mealsThisWeek) { this.mealsThisWeek = mealsThisWeek; }

    public int getNotificationsSent() { return notificationsSent; }
    public void setNotificationsSent(int notificationsSent) { this.notificationsSent = notificationsSent; }
}