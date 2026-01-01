package com.romash.great_kart.controller;


import com.romash.great_kart.entity.Product;
import com.romash.great_kart.repository.repository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;


@RestController
public class ProductController {
    @Autowired
    private repository Repository;

    @GetMapping("/products")
    public List<Product> getAllProducts(){
        return Repository.findAll();
    }


    @PostMapping("/products")
    public Product addProduct(@RequestBody Product product){
        return Repository.save(product);
    }

    @GetMapping("/products/{id}")
    public ResponseEntity<?>  searchProduct(@PathVariable Long id){
        Optional<Product> product = Repository.findById(id);
     /*   if (product.isPresent()) {

            return ResponseEntity.ok(product.get());
        }
        return ResponseEntity.notFound().build();*/
        return Repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // GET-- Getting the resource
    //Post-- Add new resource
    //Patch--Update new resource
    //put--Replace existing resource
    //Delete--Delete a resource
    @PatchMapping("/products")
    public Product updateProduct(@RequestBody Product product){
        //validate if product exist before saving
        return Repository.save(product);
    }
    @DeleteMapping("/products/{id}")
    public void delete(@PathVariable Long id){
        Repository.deleteById(id);
    }
}
