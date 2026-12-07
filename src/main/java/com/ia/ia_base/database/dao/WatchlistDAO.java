package com.ia.ia_base.database.dao;

import com.ia.ia_base.models.Watchlist;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class WatchlistDAO extends BaseDAO<Watchlist> {

    @Override
    public List<Watchlist> findAll() throws SQLException {
        String sql = "SELECT * FROM watchlist ORDER BY id";
        return executeQuery(sql);
    }

    @Override
    public Watchlist findById(int id) throws SQLException {
        String sql = "SELECT * FROM watchlist WHERE id = ?";
        List<Watchlist> results = executeQuery(sql, id);
        return results.isEmpty() ? null : results.get(0);
    }

    /** Returns the configuration of one user, or null if none is saved. */
    public Watchlist findByUserId(int userId) throws SQLException {
        String sql = "SELECT * FROM watchlist WHERE user_id = ?";
        List<Watchlist> results = executeQuery(sql, userId);
        return results.isEmpty() ? null : results.get(0);
    }

    @Override
    public int create(Watchlist watchlist) throws SQLException {
        String sql = "INSERT INTO watchlist (name, user_id) VALUES (?, ?)";
        return executeUpdate(sql, watchlist.getName(), watchlist.getUserId());
    }

    @Override
    public int update(Watchlist watchlist) throws SQLException {
        String sql = "UPDATE watchlist SET name = ?, user_id = ? WHERE id = ?";
        return executeUpdate(sql, watchlist.getName(), watchlist.getUserId(), watchlist.getId());
    }

    @Override
    public int delete(int id) throws SQLException {
        String sql = "DELETE FROM watchlist WHERE id = ?";
        return executeUpdate(sql, id);
    }

    @Override
    protected Watchlist mapResultSetToEntity(ResultSet rs) throws SQLException {
        Watchlist watchlist = new Watchlist();
        watchlist.setId(rs.getInt("id"));
        watchlist.setName(rs.getString("name"));
        watchlist.setUserId(rs.getInt("user_id"));
        return watchlist;
    }
}