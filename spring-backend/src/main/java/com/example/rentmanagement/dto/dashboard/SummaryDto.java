package com.example.rentmanagement.dto.dashboard;

public class SummaryDto {
    private int totalProperties;
    private int totalTenants;
    private int monthlyRevenue;
    private int pendingPayments;

    public int getTotalProperties() {
        return totalProperties;
    }

    public void setTotalProperties(int totalProperties) {
        this.totalProperties = totalProperties;
    }

    public int getTotalTenants() {
        return totalTenants;
    }

    public void setTotalTenants(int totalTenants) {
        this.totalTenants = totalTenants;
    }

    public int getMonthlyRevenue() {
        return monthlyRevenue;
    }

    public void setMonthlyRevenue(int monthlyRevenue) {
        this.monthlyRevenue = monthlyRevenue;
    }

    public int getPendingPayments() {
        return pendingPayments;
    }

    public void setPendingPayments(int pendingPayments) {
        this.pendingPayments = pendingPayments;
    }
}
