CREATE DATABASE retirement_db;

USE retirement_db;

CREATE TABLE clients (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100),
    initial_investment DOUBLE,
    annual_contribution DOUBLE,
    interest_rate DOUBLE,
    years INT
);