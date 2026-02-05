package com.in28minutes.springboot.myfirstwebapp.login;

import java.net.PasswordAuthentication;

import org.springframework.stereotype.Service;

@Service
public class AuthenticationService {

	public boolean authenticate(String paasword, String username) {

		boolean isValidname = username.equalsIgnoreCase("in28minutes");
		boolean isValidpassword = paasword.equalsIgnoreCase("dummy");
		return isValidname && isValidpassword;
	}
}
