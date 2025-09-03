package com.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Entity.ProductEntity;
import com.Service.ProductService;

@RestController
@RequestMapping("/getprDetails")
public class ProductController {
	@Autowired
    private ProductService proservice;
	@PostMapping("/prodetail")
    public String savepro(@RequestBody List<ProductEntity> pro) {
        return proservice.savepro(pro);
    }
	@GetMapping("/prores")
    public List<ProductEntity> getAllproduct() {
        return proservice.getAllproduct();
    } 
}
