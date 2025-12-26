package com.spring.web.SpringWebApp.services;

import com.spring.web.SpringWebApp.model.Product;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.spring.web.SpringWebApp.reopsitory.ProductRepo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class ProductService {
	
	@Autowired
	ProductRepo repo;

	List<Product> products = new ArrayList<>(Arrays.asList(
			new Product(101,"Iphone",800),
			new Product(102,"samsung",800),
			new Product(103,"micromax",800),
			new Product(104,"nokia",800)));
	
	public List<Product> getProducts(){ 	
//		return products;
		return repo.findAll();
	}

	public Product getProductById(int prodId) {
//		return products.stream().filter(p -> p.getProductId() == prodId)
//				.findFirst().orElse(new Product(100,"No Item:",200));
		return repo.findById(prodId).orElse(new Product(000,"None",000));
	}
	
	public void appProduct(Product proud)
	{
//		products.add(proud);
		repo.save(proud);
	}

	public void updateProduct(Product prod) {
		int index = 0;
//		for(int i = 0; i < products.size();i++)
//		{
//			if(products.get(i).getProductId() == prod.getProductId())
//			{
//				index = i;
//			}
//			products.set(index, prod);
//		}
		repo.save(prod);
	}
	
	public void deleteProduct(int prodId) {
//		int index = 0;
//		for(int i =0; i < products.size(); i++)
//		{
//			if(products.get(i).getProductId() == prodId)
//			{
//				index = i;
//			}
//		}
//		products.remove(index);
		repo.deleteById(prodId);
	}
	
}
