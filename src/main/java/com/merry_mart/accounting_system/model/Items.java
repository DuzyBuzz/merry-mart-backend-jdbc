package com.merry_mart.accounting_system.model;

import java.math.BigDecimal;

public class Items {

    public int getItemId() {
        return itemId;
    }

    public void setItemId(int itemId) {
        this.itemId = itemId;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getCapitalCost() {
        return capitalCost;
    }

    public void setCapitalCost(BigDecimal capitalCost) {
        this.capitalCost = capitalCost;
    }

    public BigDecimal getSellingPrice() {
        return sellingPrice;
    }

    public void setSellingPrice(BigDecimal sellingPrice) {
        this.sellingPrice = sellingPrice;
    }

    public int getStockQuantity() {
        return stockQuantity;
    }

    public void setStockQuantity(int stockQuantity) {
        this.stockQuantity = stockQuantity;
    }

    public int getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(int categoryId) {
        this.categoryId = categoryId;
    }

    public Items(int itemId, String itemName, String description, BigDecimal capitalCost, BigDecimal sellingPrice, int stockQuantity, int categoryId) {
        this.itemId = itemId;
        this.itemName = itemName;
        this.description = description;
        this.capitalCost = capitalCost;
        this.sellingPrice = sellingPrice;
        this.stockQuantity = stockQuantity;
        this.categoryId = categoryId;
    }

    private int itemId;
    private  String itemName;
    private  String description;
    private BigDecimal capitalCost;
    private BigDecimal sellingPrice;
    private int stockQuantity;
    private int categoryId;
}
