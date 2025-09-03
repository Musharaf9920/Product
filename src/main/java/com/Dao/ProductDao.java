package com.Dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;


import com.Entity.ProductEntity;
import com.Repository.ProductRepository;

@Repository
public class ProductDao {
	 @Autowired
	    private ProductRepository repro;
	 
	public String savepro(List<ProductEntity> pro) {
		repro.saveAll(pro);
		return "saved succesfully";
	}

	public List<ProductEntity> getAllproduct() {
		return repro.findAll();
	}
	
}
