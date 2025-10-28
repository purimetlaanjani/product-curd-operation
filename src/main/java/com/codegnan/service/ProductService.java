package com.codegnan.service;

import java.util.List;

import com.codegnan.model.Product;




public interface ProductService  {
	public  Product saveProduct(Product  product);
	

	public Product findByProductId(Long Id);

	

	public  Product updateProduct(Long Id, Product product) ;
		

	public void deleteProduct(Long Id);

	

	public List<Product> findAllProduct();

	
}