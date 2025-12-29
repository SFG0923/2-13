package org.example;

import java.util.Arrays;

public final class IncomeCertificate {
    private final int year;
    private final String citizenName;
    private final String organization;
    private final double[] monthlyIncomes;

    public IncomeCertificate(int year, String citizenName, String organization, double[] monthlyIncomes) {
        if (monthlyIncomes.length != 12) {
            throw new IllegalArgumentException("Должно быть ровно 12 значений ежемесячного дохода.");
        }
        this.year = year;
        this.citizenName = citizenName;
        this.organization = organization;
        this.monthlyIncomes = Arrays.copyOf(monthlyIncomes, monthlyIncomes.length);
    }

    public int getYear() {
        return year;
    }

    public String getCitizenName() {
        return citizenName;
    }

    public String getOrganization() {
        return organization;
    }

    public double[] getMonthlyIncomes() {
        return Arrays.copyOf(monthlyIncomes, monthlyIncomes.length);
    }
}