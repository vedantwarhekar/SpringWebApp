package com.spring.web.SpringWebApp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

//import org.springframework.stereotype.Component;

//@Component
@Entity
public class Product {
   
	@Id
	private int productId;
	private String productName;
	private int price;
	
	public Product() {
	    }
	
	public Product(int id, String name, int price) {
		this.productId = id;
		this.productName = name;
		this.price = price;
	}
	
	public int getProductId() {
		return productId;
	}
	public void setProductId(int productId) {
		this.productId = productId;
	}
	public String getProductName() {
		return productName;
	}
	public void setProductName(String productName) {
		this.productName = productName;
	}
	public int getPrice() {
		return price;
	}
	public void setPrice(int price) {
		this.price = price;
	}
	
	
}
