package com.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Dao.ProductDao;
import com.Entity.ProductEntity;
@Service
public class ProductService {
	@Autowired
    private ProductDao prodao;
	
	public String savepro(List<ProductEntity> pro) {
		return prodao.savepro(pro);
	}

	public List<ProductEntity> getAllproduct() {
		// TODO Auto-generated method stub
		return prodao.getAllproduct();
	}

}
