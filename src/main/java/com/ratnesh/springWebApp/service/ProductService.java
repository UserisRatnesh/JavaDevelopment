package com.ratnesh.springWebApp.service;

import com.ratnesh.springWebApp.model.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class ProductService {

    List<Product> productList = new ArrayList<>(Arrays.asList(
            new Product(101,"Shoe", 4789),
            new Product(102, "Iphone", 50000),
            new Product(103, "Headphone", 4500)));

    public List<Product> getProducts() {
        return this.productList;
    }

    public Product getProductById(int productId){
        return productList.stream()
                .filter(p -> p.getProductId() == productId)
                .findFirst().orElse(new Product(100,"No Item", 4789));
    }

    public void addProduct(Product product){
        this.productList.add(product);
    }

    public void updateProduct(Product product){
      int index =  -1;
      for(int i=0;i<this.productList.size();i++){
          if(this.productList.get(i).getProductId() == product.getProductId()){
              index = i;
              break;
          }
      }
      if(index != -1){
          this.productList.set(index,product);
      }
    }

    public void deleteProduct(int productId) {
        int index = -1;
        for(int i=0;i<this.productList.size();i++){
            if(this.productList.get(i).getProductId() == productId){
                index = i;
                break;
            }
        }

        if(index != -1){
            this.productList.remove(index);
        }

    }
}
