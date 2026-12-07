package com.ia.ia_base.database.dao;

import com.ia.ia_base.models.Holdings;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class HoldingsDAO extends BaseDAO<Holdings> {

    @Override
    public List<Holdings> findAll() throws SQLException {
        String sql = "SELECT * FROM holdings ORDER BY id";
        return executeQuery(sql);
    }

    @Override
    public Holdings findById(int id) throws SQLException {
        String sql = "SELECT * FROM holdings WHERE id = ?";
        List<Holdings> results = executeQuery(sql, id);
        return results.isEmpty() ? null : results.get(0);
    }

    public Holdings findByUserId(int userId) throws SQLException {
        String sql = "SELECT * FROM holdings WHERE user_id = ?";
        List<Holdings> results = executeQuery(sql, userId);
        return results.isEmpty() ? null : results.get(0);
    }

    @Override
    public int create(Holdings holding) throws SQLException {
        String sql = "INSERT INTO holdings (name, user_id) VALUES (?, ?)";
        return executeUpdate(sql, holding.getName(), holding.getUserId());
    }

    @Override
    public int update(Holdings holding) throws SQLException {
        String sql = "UPDATE holdings SET name = ?, user_id = ? WHERE id = ?";
        return executeUpdate(sql, holding.getName(), holding.getUserId(), holding.getId());
    }

    @Override
    public int delete(int id) throws SQLException {
        String sql = "DELETE FROM holdings WHERE id = ?";
        return executeUpdate(sql, id);
    }

    @Override
    protected Holdings mapResultSetToEntity(ResultSet rs) throws SQLException {
        Holdings holding = new Holdings();
        holding.setId(rs.getInt("id"));
        holding.setName(rs.getString("name"));
        holding.setUserId(rs.getInt("user_id"));
        return holding;
    }
}