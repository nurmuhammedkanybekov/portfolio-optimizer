package com.student.portfolio;

public class Asset {
    private String ticker;
    private double currentPrice;
    private double expectedReturn; 
    private double risk;           

    public Asset(String ticker, double currentPrice, double expectedReturn, double risk) {
        this.ticker = ticker;
        this.currentPrice = currentPrice;
        this.expectedReturn = expectedReturn;
        this.risk = risk;
    }

    public String getTicker() {
        return ticker;
    }

    public double getCurrentPrice() {
        return currentPrice;
    }

    public double getExpectedReturn() {
        return expectedReturn;
    }

    public double getRisk() {
        return risk;
    }

    @Override
    public String toString() {
        return String.format("Asset: %s | Price: $%.2f | Return: %.1f%% | Risk: %.1f%%",
                ticker, currentPrice, expectedReturn * 100, risk * 100);
    }
}