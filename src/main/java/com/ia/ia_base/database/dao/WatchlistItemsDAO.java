package com.ia.ia_base.database.dao;

import com.ia.ia_base.models.WatchlistItems;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class WatchlistItemsDAO extends BaseDAO<WatchlistItems> {

    @Override
    public List<WatchlistItems> findAll() throws SQLException {
        String sql = "SELECT * FROM watchlist_items ORDER BY id";
        return executeQuery(sql);
    }

    @Override
    public WatchlistItems findById(int id) throws SQLException {
        String sql = "SELECT * FROM watchlist_items WHERE id = ?";
        List<WatchlistItems> results = executeQuery(sql, id);
        return results.isEmpty() ? null : results.get(0);
    }

    /** Returns the configuration of one user, or null if none is saved. */
    public WatchlistItems findByUserId(int userId) throws SQLException {
        String sql = "SELECT * FROM watchlist_items WHERE user_id = ?";
        List<WatchlistItems> results = executeQuery(sql, userId);
        return results.isEmpty() ? null : results.get(0);
    }

    @Override
    public int create(WatchlistItems watchlistItems) throws SQLException {
        String sql = "INSERT INTO watchlist_items (ticker_symbol, watchlist_id) VALUES (?, ?)";
        return executeUpdate(sql, watchlistItems.getTickerSymbol(), watchlistItems.getWatchlistId());
    }

    @Override
    public int update(WatchlistItems watchlistItems) throws SQLException {
        String sql = "UPDATE watchlist_items SET ticker_symbol = ?, watchlist_id = ? WHERE id = ?";
        return executeUpdate(sql, watchlistItems.getTickerSymbol(), watchlistItems.getWatchlistId(), watchlistItems.getId());
    }

    @Override
    public int delete(int id) throws SQLException {
        String sql = "DELETE FROM watchlist_items WHERE id = ?";
        return executeUpdate(sql, id);
    }

    @Override
    protected WatchlistItems mapResultSetToEntity(ResultSet rs) throws SQLException {
        WatchlistItems watchlistItems = new WatchlistItems();
        watchlistItems.setId(rs.getInt("id"));
        watchlistItems.setTickerSymbol(rs.getString("ticker_symbol"));
        watchlistItems.setWatchlistId(rs.getInt("watchlist_id"));
        return watchlistItems;
    }
}