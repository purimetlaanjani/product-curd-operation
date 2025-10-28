package com.codegnan.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.codegnan.model.Product;
import com.codegnan.service.ProductService;





@RestController

public class ProductController {
	
	private static final Logger log=LoggerFactory.getLogger(ProductController.class);
	@Autowired
	private ProductService productService;
	@PostMapping("/api/products")
	@ResponseStatus(code=HttpStatus.CREATED)//201 created
	public Product createUser(@RequestBody Product product){
		log.info("ProductController::createproduct {}",product.getName());
		return productService.saveProduct(product);
	}
	@GetMapping("/api/products/{productId}")
	 public Product fetchProduct(@PathVariable Long Id) {
		 log.info("ProductController::fetchProduct for{}",Id);
		 return productService.findByProductId(Id);
		 
	 }
	@PutMapping("/api/products/{productId}")
	  public Product update(@PathVariable Long Id,@RequestBody Product inputProduct) {
		  log.info("ProductController::update for{}{}",Id,inputProduct.getName());
		  return productService.updateProduct(Id, inputProduct);
	  
	  }
	@DeleteMapping("/api/products/{Id}")
	@ResponseStatus(code=HttpStatus.NO_CONTENT)
	public void delete(@PathVariable Long Id) {
		log.info("ProductController::delete for{}",Id);
		 productService.deleteProduct(Id);
}
	 @GetMapping("/api/products")
	  public List<Product> fetchAllProducts(){
		  log.info("ProductsController::fetch all products called");
		  
		return productService.findAllProduct();
		  
	  }

}