package klu.skill7.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import klu.skill7.model.Product;
import klu.skill7.service.ProductService;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    ProductService service;

    @GetMapping
    public List<Product> getAllProducts(){
        return service.getAllProducts();
    }

    @PostMapping
    public String addProduct(@RequestBody Product product){
        return service.addProduct(product);
    }

    @GetMapping("/{id}")
    public Product getProduct(@PathVariable int id){
        return service.getProductById(id);
    }

    @PutMapping("/{id}")
    public String updateProduct(@PathVariable int id,
                                @RequestBody Product product){

        return service.updateProduct(id,product);
    }

    @DeleteMapping("/{id}")
    public String deleteProduct(@PathVariable int id){

        return service.deleteProduct(id);
    }
}