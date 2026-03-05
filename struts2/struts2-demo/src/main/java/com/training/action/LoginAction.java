package com.training.action;

import javax.servlet.http.HttpSession;

import org.apache.struts2.ServletActionContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.opensymphony.xwork2.ActionContext;
import com.opensymphony.xwork2.ActionSupport;
import com.opensymphony.xwork2.ModelDriven;
import com.opensymphony.xwork2.util.ValueStack;
import com.training.dao.UserDAO;
import com.training.entity.User;


@Component("loginAction")
public class LoginAction extends ActionSupport implements ModelDriven<User>{
	
	
	private User user = new User();
	public User getUser() {
		return user;
	}
	public void setUser(User user) {
		this.user = user;
	}
	@Autowired
    private UserDAO userDAO; 
	
	 public String execute() {
		 
		 ValueStack stack = ActionContext.getContext().getValueStack();
	

	      
	       User userDb = userDAO.validateUser(user.getUsername(), user.getPassword());

	        if (user != null) {

	        	//ActionContext.getContext().getValueStack().push(user);
	        	
	        	user.setRole(userDb.getRole());
				
				  HttpSession session = ServletActionContext .getRequest() .getSession();
				 
				  session.setAttribute("user", user.getUsername()); 
				  session.setAttribute("role", user.getRole());
				 
				 	            
	            	

	            if ("ADMIN".equalsIgnoreCase(user.getRole())) {
	                return "admin";
	            }

	            if ("CUSTOMER".equalsIgnoreCase(user.getRole())) {
	                return "customer";
	            }
	        }

	        return ERROR;
	    }

		
	@Override
	public User getModel() {
		
		
		return user;
	}

	

}