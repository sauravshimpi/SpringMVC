package com.demo.Dao;

import com.demo.beans.MyUser2;

public interface LoginDao {



	MyUser2 authenticateUser(String u1, String pass);

	
}
