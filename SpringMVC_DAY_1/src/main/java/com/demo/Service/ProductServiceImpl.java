package com.demo.Service;



import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.Dao.ProductDao;
import com.demo.beans.Product;

@Service
public class ProductServiceImpl  implements ProductService{

	@Autowired
	ProductDao pdao;
	
	@Override
	public List<Product> getAllProduct() {
		// TODO Auto-generated method stub
		return pdao.findAllProduct();
	}

}
