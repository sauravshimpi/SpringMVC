package com.demo.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.Dao.LoginDao;
import com.demo.beans.MyUser2;

@Service
public class LoginServiceImpl implements LoginService {

	@Autowired
	private LoginDao ldao;
	
	
	@Override
	public MyUser2 validateUser(String u1, String pass) {
		// TODO Auto-generated method stub
		System.out.println("ValidateUSer");
		return ldao.authenticateUser(u1,pass);
		
	}

	
}
