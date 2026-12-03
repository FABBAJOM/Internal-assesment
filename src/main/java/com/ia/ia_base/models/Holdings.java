package com.ia.ia_base.models;

public class Portfolio {
    private int portfolioId;
    private String portfolioName;
    private int userId;

    public Portfolio(int portfolioId, String portfolioName, int userId) {
        this.portfolioId = portfolioId;
        this.portfolioName = portfolioName;
        this.userId = userId;
    }

    public int getPortfolioId() {
        return portfolioId;
    }

    public String getPortfolioName() {
        return portfolioName;
    }

    public int getUserId() {
        return userId;
    }

    public void setPortfolioId(int portfolioId) {
        this.portfolioId = portfolioId;
    }

    public void setPortfolioName(String portfolioName) {
        this.portfolioName = portfolioName;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

}
