package com.training.action;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import com.opensymphony.xwork2.ActionSupport;
import com.training.dao.ProductDAO;
import com.training.entity.Product;

public class CustomerDashboardAction extends ActionSupport  {

	
	@Autowired
    private ProductDAO prodDao; 
	  private List<Product> productList;

    @Override
    public String execute() {
        productList = prodDao.viewProducts();
        return SUCCESS;
    }

    public List<Product> getProductList() {
        return productList;
    }

	

}
