package com.merry_mart.accounting_system.repository;

import com.merry_mart.accounting_system.model.Category;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class CategoryRepository {

    private final JdbcTemplate jdbcTemplate;

    public CategoryRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    // ------------------ CREATE ------------------
    public void createCategory(Category category) {
        String sql = "INSERT INTO category (category_name, description) VALUES (?, ?)";
        jdbcTemplate.update(sql, category.getCategoryName(), category.getDescription());
    }

    // ------------------ READ ------------------
    public List<Category> selectAllCategories() {
        String sql = "SELECT * FROM category";
        return jdbcTemplate.query(sql, (rs, rowNum) ->
                new Category(
                        rs.getInt("category_id"),
                        rs.getString("category_name"),
                        rs.getString("description")
                )
        );
    }

    public Category selectCategoryById(int id) {
        String sql = "SELECT * FROM category WHERE category_id = ?";
        return jdbcTemplate.queryForObject(sql, (rs, rowNum) ->
                new Category(
                        rs.getInt("category_id"),
                        rs.getString("category_name"),
                        rs.getString("description")
                ), id
        );
    }

    // ------------------ UPDATE ------------------
    public void updateCategory(Category category) {
        String sql = "UPDATE category SET category_name = ?, description = ? WHERE category_id = ?";
        jdbcTemplate.update(sql,
                category.getCategoryName(),
                category.getDescription(),
                category.getCategoryId()
        );
    }

    // ------------------ DELETE ------------------
    public void deleteCategory(int id) {
        String sql = "DELETE FROM category WHERE category_id = ?";
        jdbcTemplate.update(sql, id);
    }
}
