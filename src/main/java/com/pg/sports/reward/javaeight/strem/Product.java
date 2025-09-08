package com.pg.sports.reward.javaeight.strem;

public class Product {

	private String ProductId;
	private double productPrice;
	
	
	public Product(String productId, double productPrice) {
		ProductId = productId;
		this.productPrice = productPrice;
	}
	public String getProductId() {
		return ProductId;
	}
	public void setProductId(String productId) {
		ProductId = productId;
	}
	public double getProductPrice() {
		return productPrice;
	}
	public void setProductPrice(double productPrice) {
		this.productPrice = productPrice;
	}
	@Override
	public String toString() {
		return "Product [ProductId=" + ProductId + ", productPrice=" + productPrice + "]"; // this is better way or stringBuffer check
	}
	
	
}
