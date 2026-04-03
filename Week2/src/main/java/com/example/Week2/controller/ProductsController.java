package com.example.Week2.service;


import com.example.Week2.model.Products;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@GetMapping("/api/products")
public class ProductsController {

    @GetMapping
    public List<Products> getAllProducts(){
        return 
    }
}
