package com.demo.Dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.demo.beans.Product;


@Repository
public class ProductDaoImpl implements ProductDao {

	@Autowired
	private JdbcTemplate jdbcTemplate;
	
	
	@Override
	public List<Product> findAllProduct() {
	
		List<Product> plist = jdbcTemplate.query(
			    "select * from product",
			    (rs, num) -> {
			        Product p = new Product();

			        p.setPid(rs.getInt("pid"));
			        p.setPname(rs.getString("pname"));
			        p.setPrice(rs.getDouble("price"));
			        p.setQty(rs.get)
			        return p;
			    }
			);
		return plist;
	}

}	
