package com.ia.ia_base.database.dao;

import com.ia.ia_base.models.UserConfigurations;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class UserConfigurationDAO extends BaseDAO<UserConfigurations> {

    @Override
    public List<UserConfigurations> findAll() throws SQLException {
        String sql = "SELECT * FROM user_configurations ORDER BY id";
        return executeQuery(sql);
    }

    @Override
    public UserConfigurations findById(int id) throws SQLException {
        String sql = "SELECT * FROM user_configurations WHERE id = ?";
        List<UserConfigurations> results = executeQuery(sql, id);
        return results.isEmpty() ? null : results.get(0);
    }

    /** Returns the configuration of one user, or null if none is saved. */
    public UserConfigurations findByUserId(int userId) throws SQLException {
        String sql = "SELECT * FROM user_configurations WHERE user_id = ?";
        List<UserConfigurations> results = executeQuery(sql, userId);
        return results.isEmpty() ? null : results.get(0);
    }

    @Override
    public int create(UserConfigurations userConfig) throws SQLException {
        String sql = "INSERT INTO user_configurations (API_key, user_id) VALUES (?, ?)";
        return executeUpdate(sql, userConfig.getApiKey(), userConfig.getUserId());
    }

    @Override
    public int update(UserConfigurations userConfig) throws SQLException {
        String sql = "UPDATE user_configurations SET API_key = ?, user_id = ? WHERE id = ?";
        return executeUpdate(sql, userConfig.getApiKey(), userConfig.getUserId(), userConfig.getId());
    }

    @Override
    public int delete(int id) throws SQLException {
        String sql = "DELETE FROM user_configurations WHERE id = ?";
        return executeUpdate(sql, id);
    }

    /**
     * Converts one database row into a UserConfigurations object.
     * Called automatically by executeQuery() for each row returned.
     */
    @Override
    protected UserConfigurations mapResultSetToEntity(ResultSet rs) throws SQLException {
        UserConfigurations userConfig = new UserConfigurations();
        userConfig.setId(rs.getInt("id"));
        userConfig.setApiKey(rs.getString("API_key"));
        userConfig.setUserId(rs.getInt("user_id"));
        return userConfig;
    }
}