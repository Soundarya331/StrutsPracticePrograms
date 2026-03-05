package com.training.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.springframework.stereotype.Repository;

import com.training.entity.Product;
import com.training.util.HibernateUtil;

@Repository
public class ProductDAO {

	public void addProduct(Product product) {
		Session session = HibernateUtil.getSessionFactory().openSession();
	    Transaction tx = session.beginTransaction();

	    session.save(product);

	    tx.commit();
	    session.close();
	}
	List<Product> productList = null;

	public List<Product> viewProducts() {
		Session session = HibernateUtil.getSessionFactory().openSession();
		List<Product> productList = session.createQuery("From Product", Product.class).getResultList();
		return productList;
	}
}
