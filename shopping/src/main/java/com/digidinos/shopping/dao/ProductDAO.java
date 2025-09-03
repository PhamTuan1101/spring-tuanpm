package com.digidinos.shopping.dao;

import java.util.Date;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.digidinos.shopping.entity.Product;
import com.digidinos.shopping.model.ProductInfo;

@Repository
public class ProductDAO {

    @Autowired
    private SessionFactory sessionFactory;

    public List<Product> getAllProducts() {
        Session session = sessionFactory.getCurrentSession();
        String sql = "FROM Product p";
        Query<Product> query = session.createQuery(sql, Product.class);
        return query.getResultList();
    }
    
    public List<ProductInfo> getAllProductsInfo(){
    	Session session = sessionFactory.getCurrentSession();
    	String sql = "SELECT NEW "+ ProductInfo.class.getName()+" (p.id, p.code, p.image, p.price, p.name)"
    			+ "FROM Product p";
    	Query<ProductInfo> query = session.createQuery(sql, ProductInfo.class);
        return query.getResultList();
    }
    
    public List<ProductInfo> getProductPage(int page, int size){
    	Session sesstion = sessionFactory.getCurrentSession();
    	String sql = "SELECT NEW " + ProductInfo.class.getName() +
                " (p.id, p.code, p.image, p.price, p.name) " +
                "FROM Product p " +
                "WHERE p.isDelete = false OR p.isDelete IS NULL " +
                "ORDER BY p.id DESC";
    	Query<ProductInfo> query = sesstion.createQuery(sql, ProductInfo.class);
    	query.setFirstResult((page - 1) * size);
    	query.setMaxResults(size);
    	return query.getResultList();
    }
    
    public long countProducts() {
    	Session session = sessionFactory.getCurrentSession();
    	String sql = "SELECT count(p.id) FROM Product p";
    	Query<Long> query = session.createQuery(sql, Long.class);
    	return query.getSingleResult();
    }

    public Product getProductById(int id) {
        Session session = sessionFactory.getCurrentSession();
        return session.get(Product.class, id);
    }
    
    public ProductInfo getProductInfoById(int id) {
        Product product = getProductById(id); 
        if (product == null) return null;
        return new ProductInfo(
            product.getId(),
            product.getCode(),
            product.getImage(),
            product.getPrice(),
            product.getName()
        );
    }

    public void saveProduct(Product product) {
        Session session = sessionFactory.getCurrentSession();
        session.saveOrUpdate(product);
    }

    public void deleteProduct(Integer id) {
        Session session = sessionFactory.getCurrentSession();
        Product p = session.get(Product.class, id);
        if (p != null) {
            p.setIsDelete(true);
            p.setDeletedAt(new Date());
            session.update(p);
        }
    }
    
}
