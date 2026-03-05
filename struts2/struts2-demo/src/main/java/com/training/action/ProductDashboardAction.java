package com.training.action;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import com.opensymphony.xwork2.ActionSupport;
import com.opensymphony.xwork2.ModelDriven;
import com.training.dao.ProductDAO;
import com.training.entity.Product;

public class ProductDashboardAction extends ActionSupport implements ModelDriven<Product> {
	
	@Autowired
    private ProductDAO prodDao; 
	private Product  product = new Product();;
	public String execute() {
		
		
		return SUCCESS;
	}
	public String saveProduct() {
	    prodDao.addProduct(product);
	    return SUCCESS;
	}
	@Override
	public Product getModel() {
		
		return product;
	}
	public Product getProduct() {
		return product;
	}
	public void setProduct(Product product) {
		this.product = product;
	}

}
