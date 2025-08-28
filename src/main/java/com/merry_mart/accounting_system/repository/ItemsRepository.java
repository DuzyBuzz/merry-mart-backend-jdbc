package com.merry_mart.accounting_system.repository;

import com.merry_mart.accounting_system.model.Items;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;

@Repository
public class ItemsRepository {

    private final JdbcTemplate jdbcTemplate;

    public ItemsRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    // ------------------ CREATE ------------------
    public void createItem(Items item) {
        String sql = "INSERT INTO items (item_name, description, capital_cost, selling_price, stock_quantity, category_id) " +
                "VALUES (?, ?, ?, ?, ?, ?)";

        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(con -> {
            PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, item.getItemName());
            ps.setString(2, item.getDescription());
            ps.setBigDecimal(3, item.getCapitalCost());
            ps.setBigDecimal(4, item.getSellingPrice());
            ps.setInt(5, item.getStockQuantity());
            ps.setInt(6, item.getCategoryId());
            return ps;
        }, keyHolder);

        // Set generated ID back into the object
        if (keyHolder.getKey() != null) {
            item.setItemId(keyHolder.getKey().intValue());
        }
    }

    // ------------------ READ ------------------
    public List<Items> selectAllItems() {
        String sql = "SELECT * FROM items";
        return jdbcTemplate.query(sql, (rs, rowNum) ->
                new Items(
                        rs.getInt("item_id"),
                        rs.getString("item_name"),
                        rs.getString("description"),
                        rs.getBigDecimal("capital_cost"),
                        rs.getBigDecimal("selling_price"),
                        rs.getInt("stock_quantity"),
                        rs.getInt("category_id")
                )
        );
    }

    public Items selectItemById(int id) {
        String sql = "SELECT * FROM items WHERE item_id = ?";
        return jdbcTemplate.queryForObject(sql, (rs, rowNum) ->
                new Items(
                        rs.getInt("item_id"),
                        rs.getString("item_name"),
                        rs.getString("description"),
                        rs.getBigDecimal("capital_cost"),
                        rs.getBigDecimal("selling_price"),
                        rs.getInt("stock_quantity"),
                        rs.getInt("category_id")
                ), id
        );
    }

    // ------------------ UPDATE ------------------
    public void updateItem(Items item) {
        String sql = "UPDATE items SET item_name = ?, description = ?, capital_cost = ?, " +
                "selling_price = ?, stock_quantity = ?, category_id = ? WHERE item_id = ?";
        jdbcTemplate.update(sql,
                item.getItemName(),
                item.getDescription(),
                item.getCapitalCost(),
                item.getSellingPrice(),
                item.getStockQuantity(),
                item.getCategoryId(),
                item.getItemId()
        );
    }

    // ------------------ DELETE ------------------
    public void deleteItem(int id) {
        String sql = "DELETE FROM items WHERE item_id = ?";
        jdbcTemplate.update(sql, id);
    }
}
