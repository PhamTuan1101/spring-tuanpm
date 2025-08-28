package com.digidinos.shopping.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.digidinos.shopping.dao.ProductDAO;
import com.digidinos.shopping.entity.Product;
import com.digidinos.shopping.model.ProductInfo;

@Service
@Transactional
public class ProductService {
	@Autowired
	private ProductDAO productDAO;

	public List<ProductInfo> getProductInfos() {
		return productDAO.getAllProductsInfo();
	}

	public List<Product> getAllProducts() {
		return productDAO.getAllProducts();
	}

	public Product getProductById(Integer id) {
		return productDAO.getProductById(id);
	}
	
	public ProductInfo getProductInfoById (int id) {
		return productDAO.getProductInfoById(id);
	}
	
	public void saveProduct(Product product) {
		productDAO.saveProduct(product);
	}

	public void deleteProduct(Integer id) {
		productDAO.deleteProduct(id);
	}
	public List<ProductInfo> getProductsPage(int page, int size){
		return productDAO.getProductPage(page, size);
	}
	
	public long countProducts() {
		return productDAO.countProducts();
	}
	

}
