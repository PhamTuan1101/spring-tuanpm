package com.digidinos.shopping.model;

import com.digidinos.shopping.model.ProductInfo;

public class CartItem {
 
    private ProductInfo ProductInfo;
    private int quantity;
    

    public CartItem(ProductInfo ProductInfo, int quantity) {
        this.ProductInfo = ProductInfo;
        this.quantity = quantity;
    }
    
 
    public ProductInfo getProductInfo() {
        return ProductInfo;
    }
 
    public void setProductInfoInfo(ProductInfo ProductInfo) {
        this.ProductInfo = ProductInfo;
    
    }
    public int getQuantity() {
        return quantity;
    }
 
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
 
    public double getAmount() {
        return this.ProductInfo.getPrice() * this.quantity;
    }
    
}