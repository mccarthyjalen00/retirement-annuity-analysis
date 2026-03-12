package com.annuity.model;

public class Client {

    private String name;
    private double initialInvestment;
    private double annualContribution;
    private double interestRate;
    private int years;

    public Client(String name, double initialInvestment, double annualContribution, double interestRate, int years) {
        this.name = name;
        this.initialInvestment = initialInvestment;
        this.annualContribution = annualContribution;
        this.interestRate = interestRate;
        this.years = years;
    }

    public String getName() { return name; }
    public double getInitialInvestment() { return initialInvestment; }
    public double getAnnualContribution() { return annualContribution; }
    public double getInterestRate() { return interestRate; }
    public int getYears() { return years; }
}