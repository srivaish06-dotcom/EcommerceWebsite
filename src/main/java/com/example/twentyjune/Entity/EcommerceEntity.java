package com.example.twentyjune.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class EcommerceEntity {
   @Id
private int id;
private String productName;
private String sku;
private String category;
private String promoCode;
private String orderStatus;
private int quantity;
private int productCount;
private int stockLevel;
private int reviewCount;
private int rewardPoints;
private int orderId;
public EcommerceEntity() {
}
public EcommerceEntity(int id, String productName, String sku, String category, String promoCode, String orderStatus,
        int quantity, int productCount, int stockLevel, int reviewCount, int rewardPoints, int orderId) {
    this.id = id;
    this.productName = productName;
    this.sku = sku;
    this.category = category;
    this.promoCode = promoCode;
    this.orderStatus = orderStatus;
    this.quantity = quantity;
    this.productCount = productCount;
    this.stockLevel = stockLevel;
    this.reviewCount = reviewCount;
    this.rewardPoints = rewardPoints;
    this.orderId = orderId;
}
public int getId() {
    return id;
}
public void setId(int id) {
    this.id = id;
}
public String getProductName() {
    return productName;
}
public void setProductName(String productName) {
    this.productName = productName;
}
public String getSku() {
    return sku;
}
public void setSku(String sku) {
    this.sku = sku;
}
public String getCategory() {
    return category;
}
public void setCategory(String category) {
    this.category = category;
}
public String getPromoCode() {
    return promoCode;
}
public void setPromoCode(String promoCode) {
    this.promoCode = promoCode;
}
public String getOrderStatus() {
    return orderStatus;
}
public void setOrderStatus(String orderStatus) {
    this.orderStatus = orderStatus;
}
public int getQuantity() {
    return quantity;
}
public void setQuantity(int quantity) {
    this.quantity = quantity;
}
public int getProductCount() {
    return productCount;
}
public void setProductCount(int productCount) {
    this.productCount = productCount;
}
public int getStockLevel() {
    return stockLevel;
}
public void setStockLevel(int stockLevel) {
    this.stockLevel = stockLevel;
}
public int getReviewCount() {
    return reviewCount;
}
public void setReviewCount(int reviewCount) {
    this.reviewCount = reviewCount;
}
public int getRewardPoints() {
    return rewardPoints;
}
public void setRewardPoints(int rewardPoints) {
    this.rewardPoints = rewardPoints;
}
public int getOrderId() {
    return orderId;
}
public void setOrderId(int orderId) {
    this.orderId = orderId;
}
 

}
