package com.ia.ia_base.database.dao;

import com.ia.ia_base.models.HoldingItems;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class HoldingsItemsDAO extends BaseDAO<HoldingItems> {

    @Override
    public List<HoldingItems> findAll() throws SQLException {
        String sql = "SELECT * FROM holdings ORDER BY id";
        return executeQuery(sql);
    }

    @Override
    public HoldingItems findById(int id) throws SQLException {
        String sql = "SELECT * FROM holdings_items WHERE id = ?";
        List<HoldingItems> results = executeQuery(sql, id);
        return results.isEmpty() ? null : results.get(0);
    }

    /** Returns the configuration of one user, or null if none is saved. */
    public HoldingItems findByUserId(int userId) throws SQLException {
        String sql = "SELECT * FROM holdings_items WHERE user_id = ?";
        List<HoldingItems> results = executeQuery(sql, userId);
        return results.isEmpty() ? null : results.get(0);
    }

    @Override
    public int create(HoldingItems holdingItems) throws SQLException {
        String sql = "INSERT INTO holdings_items (ticker_symbol, quantity, buy_price, purchase_date, holdings_id) VALUES (?, ?, ?, ?, ?)";
        return executeUpdate(sql, holdingItems.getTickerSymbol(), holdingItems.getQuantity(), holdingItems.getBuyPrice(), holdingItems.getPurchaseDate(), holdingItems.getHoldingsId());
    }

    @Override
    public int update(HoldingItems holdingItems) throws SQLException {
        String sql = "UPDATE holdings_items SET ticker_symbol = ?, quantity = ?, buy_price = ?, purchase_date = ?, holdings_id = ? WHERE id = ?";
        return executeUpdate(sql, holdingItems.getTickerSymbol(), holdingItems.getQuantity(), holdingItems.getBuyPrice(), holdingItems.getPurchaseDate(), holdingItems.getHoldingsId());
    }

    @Override
    public int delete(int id) throws SQLException {
        String sql = "DELETE FROM holdings_items WHERE id = ?";
        return executeUpdate(sql, id);
    }

    @Override
    protected HoldingItems mapResultSetToEntity(ResultSet rs) throws SQLException {
        HoldingItems holdingItems = new HoldingItems();
        holdingItems.setId(rs.getInt("id"));
        holdingItems.setTickerSymbol(rs.getString("ticker_symbol"));
        holdingItems.setQuantity(rs.getInt("quantity"));
        holdingItems.setBuyPrice(rs.getInt("buy_price"));
        holdingItems.setPurchaseDate(rs.getDate("purchase_date"));
        holdingItems.setholdingsID(rs.getInt("holdings_id"));
        return holdingItems;
    }
}