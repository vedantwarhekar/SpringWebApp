package com.spring.web.SpringWebApp.controller;

import com.spring.web.SpringWebApp.services.ProductService;
import com.spring.web.SpringWebApp.model.Product;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.DeleteMapping;

import java.util.List;

@RestController
public class ProductController {

	@Autowired
	ProductService productService;

	@GetMapping("/product")
	public List<Product> getProduct() {
		return productService.getProducts();
	}
	
	@GetMapping("/products/{prodId}")
	public Product getProductById(@PathVariable int prodId) {
		return productService.getProductById(prodId);
	}
	
	@PostMapping("/products")
	public void addProduct(@RequestBody Product prod)
	{
		productService.appProduct(prod);
	}
	
	@PutMapping("/products")
    public void updateProduct(@RequestBody Product prod) {
    	productService.updateProduct(prod);
    }
	
	@DeleteMapping("/products/{prodId}")
	public void deleteProduct(@PathVariable int prodId)
	{
		productService.deleteProduct(prodId);
	}
}
