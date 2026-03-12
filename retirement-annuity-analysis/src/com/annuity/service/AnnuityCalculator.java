package com.annuity.service;

public class AnnuityCalculator {

    // Future Value
    public static double calculateFutureValue(double pv, double rate, int years) {
        return pv * Math.pow(1 + rate, years);
    }

    // Present Value
    public static double calculatePresentValue(double fv, double rate, int years) {
        return fv / Math.pow(1 + rate, years);
    }

    // Compound Interest
    public static double compoundInterest(double principal, double rate, int years) {
        return principal * Math.pow(1 + rate, years);
    }

}