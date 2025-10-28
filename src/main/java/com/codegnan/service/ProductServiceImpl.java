package com.codegnan.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.codegnan.model.Product;
import com.codegnan.repository.ProductRepository;

@Service

public  class ProductServiceImpl implements ProductService {
	@Autowired
	private ProductRepository productrepository;

	@Override
	public Product saveProduct(Product product) {
		
		return productrepository.save(product);
	}

	@Override
	public Product findByProductId(Long id) {
		Optional<Product> optional = productrepository.findById(null);
		if (optional.isPresent()) {
			return optional.get();
		} else {
			throw new RuntimeException("Product Not Found In DB");
		}

	}

	@Override
	public Product updateProduct(Long Id, Product product) {
		Product dbProduct=findByProductId(Id);
		dbProduct.setName(product.getName());
		dbProduct.setDescription(product.getDescription());
		dbProduct.setPrice(product.getPrice());
		dbProduct.setStock(product.getStock());
		return productrepository.save(dbProduct);
	}

	@Override
	public void deleteProduct(Long Id) {
		Product product = findByProductId(Id);
		productrepository.delete(product);
		System.out.println("Product With Id : " + Id + " Deleted Succesfully");
	}
		
	

	@Override
	public List<Product> findAllProduct() {
		// TODO Auto-generated method stub
		return productrepository.findAll();
	}

}