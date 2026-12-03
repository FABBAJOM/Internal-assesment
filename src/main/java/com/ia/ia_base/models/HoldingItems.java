package com.ia.ia_base.models;

import java.util.Date;

public class PortfolioItems {
    private int portfolioItemsId;
    private String tickerSymbol;
    private float quantity;
    private float buyPrice;
    private Date purchaseDate;

    public PortfolioItems(int portfolioItemsId, String tickerSymbol, float quantity, float buyPrice, Date purchaseDate) {
        this.portfolioItemsId = portfolioItemsId;
        this.tickerSymbol = tickerSymbol;
        this.quantity = quantity;
        this.buyPrice = buyPrice;
        this.purchaseDate = purchaseDate;
    }

    public int getPortfolioItemsId() {
        return portfolioItemsId;
    }

    public String getTickerSymbol() {
        return tickerSymbol;
    }

    public float getQuantity() {
        return quantity;
    }

    public float getBuyPrice() {
        return buyPrice;
    }

    public Date getPurchaseDate() {
        return purchaseDate;
    }

    public void setPortfolioItemsId(int portfolioItemsId) {
        this.portfolioItemsId = portfolioItemsId;
    }

    public void setTickerSymbol(String tickerSymbol) {
        this.tickerSymbol = tickerSymbol;
    }

    public void setQuantity(float quantity) {
        this.quantity = quantity;
    }

    public void setBuyPrice(float buyPrice) {
        this.buyPrice = buyPrice;
    }

    public void setPurchaseDate(Date purchaseDate) {
        this.purchaseDate = purchaseDate;
    }
}
