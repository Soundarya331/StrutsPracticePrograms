package com.training.action;

import javax.servlet.http.HttpSession;

import org.apache.struts2.ServletActionContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.opensymphony.xwork2.ActionSupport;
import com.training.dao.UserDAO;
import com.training.entity.User;


@Component("loginAction")
public class LoginAction extends ActionSupport {
	
	private String username;
	private String password;
	@Autowired
    private UserDAO userDAO; 
	 public String execute() {

	      
	        User user = userDAO.validateUser(username, password);

	        if (user != null) {

	            HttpSession session = ServletActionContext
	                                    .getRequest()
	                                    .getSession();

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
	public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
//    public void setUserDAO(UserDAO userDAO) {
//        this.userDAO = userDAO;
//    }
//
//    public UserDAO getUserDAO() {
//        return userDAO;
//    }
	

	

}
