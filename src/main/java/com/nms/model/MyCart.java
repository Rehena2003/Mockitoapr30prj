package com.nms.model;

import java.util.List;

import com.nms.pservice.ProductService;

public class MyCart {
	private ProductService pservice;
	
	private List<Product> cart;
	
	
	public ProductService getProductService() {
		return pservice;
	}
	
	public void setProductService(ProductService pservice) {
		this.pservice = pservice;
	}

	public List<Product> getCart() {
		return cart;
	}

	public void setCart(List<Product> cart) {
		this.cart = cart;
	}
	
	public float getCartValue() {
	    float cartValue = 0.0f;

	    for (Product product : cart) {
	        cartValue += pservice.getPrice(product) * product.getQty();
	    }

	    return cartValue;
	}
	

}
