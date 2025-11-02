
package com.in28min.springboot.myfirstwebapp.hello;

import org.springframework.stereotype.Service;

@Service
public class AuthenticationController {
	
	public boolean authenticate(String username,String password)
	{
		boolean isvalidname=username.equalsIgnoreCase("florence");
		boolean isvalidpassword= password.equalsIgnoreCase("angelina");
		return isvalidname & isvalidpassword;
	}

}
