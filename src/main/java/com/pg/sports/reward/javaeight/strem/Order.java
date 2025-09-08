package com.pg.sports.reward.javaeight.strem;

import java.util.List;

public class Order {

	private String productId;
	
	private List<Product> product;

	
	
	public Order(String productId, List<Product> product) {
		super();
		this.productId = productId;
		this.product = product;
	}

	public String getProductId() {
		return productId;
	}

	public void setProductId(String productId) {
		this.productId = productId;
	}

	public List<Product> getProduct() {
		return product;
	}

	public void setProduct(List<Product> product) {
		this.product = product;
	}

	@Override
	public String toString() {
		return "Order [productId=" + productId + ", product=" + product + "]";
	}
	
}
