package com.ia.ia_base.models;

import java.util.Date;

public class HoldingItems {
    private int id;
    private String tickerSymbol;
    private float quantity;
    private float buyPrice;
    private Date purchaseDate;
    private int holdingsID;

    public HoldingItems(int id, String tickerSymbol, float quantity, float buyPrice, Date purchaseDate, int holdingsID) {
        this.id = id;
        this.tickerSymbol = tickerSymbol;
        this.quantity = quantity;
        this.buyPrice = buyPrice;
        this.purchaseDate = purchaseDate;
        this.holdingsID = holdingsID;
    }

    public HoldingItems() {}

    public int getId() {
        return id;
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

    public int getHoldingsId() {
        return holdingsID;
    }

    public void setId(int id) {
        this.id = id;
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

    public void setholdingsID(int holdingsID) {
        this.holdingsID = holdingsID;
    }
}
