package com.annuity.analysis;

import com.annuity.model.Client;
import com.annuity.service.AnnuityCalculator;

public class ProjectionService {

    public static void generateProjection(Client client) {

        double futureValue = AnnuityCalculator.calculateFutureValue(
                client.getInitialInvestment(),
                client.getInterestRate(),
                client.getYears()
        );

        System.out.println("Retirement Projection for " + client.getName());
        System.out.println("Years Invested: " + client.getYears());
        System.out.println("Projected Value: $" + futureValue);
    }

}