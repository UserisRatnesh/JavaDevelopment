package com.ratnesh.springWebApp.controller;

import com.ratnesh.springWebApp.model.Product;
import com.ratnesh.springWebApp.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProductController {

    @Autowired
    ProductService productService;

    @GetMapping("/products")
    public List<Product> getProducts(){
        System.out.println("GetProducts is working fine");
        return productService.getProducts();
    }

    @GetMapping("/product/{productId}")
    public Product getProductById(@PathVariable int productId){
        return productService.getProductById(productId);
    }

    @PostMapping("/products")
    public void addProduct(@RequestBody Product product){
        System.out.println("Adding product " + product);
        productService.addProduct(product);
    }

    @PutMapping("/products")
    public void updateProduct(@RequestBody Product product){
        productService.updateProduct(product);
    }

    @DeleteMapping("products/{productId}")
    public void deleteProductById(@PathVariable int productId){
        productService.deleteProduct(productId);
    }
}
