package com.Repository;

import org.springframework.data.jpa.repository.JpaRepository;


import com.Entity.ProductEntity;


	public interface ProductRepository extends JpaRepository<ProductEntity, Integer> {
}
