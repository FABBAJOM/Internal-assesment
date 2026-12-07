package com.ia.ia_base.models;

public class WatchlistItems {
    private int id;
    private String tickerSymbol;
    private int watchlistId;

    public WatchlistItems(int id, String tickerSymbol, int watchlistId) {
        this.id = id;
        this.tickerSymbol = tickerSymbol;
        this.watchlistId = watchlistId;
    }

    public WatchlistItems() {}

    public int getWatchlistId() {
        return watchlistId;
    }

    public void setWatchlistId(int watchlistId) {
        this.watchlistId = watchlistId;
    }

    public String getTickerSymbol() {
        return tickerSymbol;
    }

    public void setTickerSymbol(String tickerSymbol) {
        this.tickerSymbol = tickerSymbol;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}
