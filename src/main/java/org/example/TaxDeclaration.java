package org.example;

import java.util.Arrays;

public final class TaxDeclaration {
    private final int year;
    private final String citizenName;
    private final double[] monthlyIncomes = new double[12];
    private final double[] cumulativeIncomes = new double[12];
    private final double[] cumulativeTaxes = new double[12];

    private static final double LOWER_THRESHOLD = 24000.0;
    private static final double UPPER_THRESHOLD = 240000.0;
    private static final double MID_RATE = 0.13;
    private static final double HIGH_RATE = 0.20;

    public TaxDeclaration(int year, String citizenName, IncomeCertificate... certificates) {
        this.year = year;
        this.citizenName = citizenName;
        for (IncomeCertificate cert : certificates) {
            double[] incomes = cert.getMonthlyIncomes();
            for (int i = 0; i < 12; i++) {
                this.monthlyIncomes[i] += incomes[i];
            }
        }

        double currentTotal = 0;
        for (int i = 0; i < 12; i++) {
            currentTotal += this.monthlyIncomes[i];
            this.cumulativeIncomes[i] = currentTotal;
            this.cumulativeTaxes[i] = calculateTax(currentTotal);
        }
    }

    private double calculateTax(double totalIncome) {
        if (totalIncome <= LOWER_THRESHOLD) {
            return 0.0;
        } else if (totalIncome <= UPPER_THRESHOLD) {
            return (totalIncome - LOWER_THRESHOLD) * MID_RATE;
        } else {
            double taxMid = (UPPER_THRESHOLD - LOWER_THRESHOLD) * MID_RATE;
            double taxHigh = (totalIncome - UPPER_THRESHOLD) * HIGH_RATE;
            return taxMid + taxHigh;
        }
    }

    public int getYear() {
        return year;
    }

    public String getCitizenName() {
        return citizenName;
    }

    public double[] getMonthlyIncomes() {
        return Arrays.copyOf(monthlyIncomes, 12);
    }

    public double[] getCumulativeIncomes() {
        return Arrays.copyOf(cumulativeIncomes, 12);
    }

    public double[] getCumulativeTaxes() {
        return Arrays.copyOf(cumulativeTaxes, 12);
    }

    public double getTotalAnnualTax() {
        return cumulativeTaxes[11];
    }
}