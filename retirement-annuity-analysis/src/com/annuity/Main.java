package com.annuity;

import com.annuity.model.Client;
import com.annuity.analysis.ProjectionService;
import com.annuity.database.DatabaseManager;

public class Main {

    public static void main(String[] args) {

        // Connect to database
        DatabaseManager.connect();

        Client client = new Client(
                "John Doe",
                10000,
                5000,
                0.07,
                20
        );

        ProjectionService.generateProjection(client);
    }
}