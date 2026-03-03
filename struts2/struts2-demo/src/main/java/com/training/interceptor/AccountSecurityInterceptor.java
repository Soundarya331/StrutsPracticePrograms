package com.training.interceptor;

import org.apache.struts2.dispatcher.Parameter;

import com.opensymphony.xwork2.ActionInvocation;
import com.opensymphony.xwork2.interceptor.AbstractInterceptor;

public class AccountSecurityInterceptor  extends AbstractInterceptor{

	@Override
	public String intercept(ActionInvocation invocation) throws Exception {
		System.out.println("Security check before action");
		Parameter param = invocation.getInvocationContext()
                .getParameters()
                .get("username");

		String username = param != null ? param.getValue() : null;
		
		if("blockedUser".equals(username)) {
			System.out.println("Account is locked");
			return "locked";
		}
		String results = invocation.invoke();
		System.out.println("After action execution ");
		return results;
	}

}
