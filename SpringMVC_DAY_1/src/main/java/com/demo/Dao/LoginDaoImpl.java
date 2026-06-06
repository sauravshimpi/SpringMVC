package com.demo.Dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.demo.beans.MyUser2;

@Repository
public class LoginDaoImpl implements LoginDao {

	@Autowired
	private JdbcTemplate jdbctemp;
		

	@Override
	public MyUser2 authenticateUser(String u1, String pass) {
		// TODO Auto-generated method stub
		System.out.println("authenticateUSer");
		
		@SuppressWarnings("deprecation")
		MyUser2 user1 = jdbctemp.queryForObject("select uname,role from myuser2 where Uname =? and pass =?" ,new Object[] {u1,pass},
				(rs,num) ->
				{
					
					MyUser2 u = new MyUser2();
					u.setUname(rs.getString(1));
					u.setRole(rs.getString(2));
					return u;
					
				});
		
		System.out.println(user1);
		
		return user1;
	}

}
