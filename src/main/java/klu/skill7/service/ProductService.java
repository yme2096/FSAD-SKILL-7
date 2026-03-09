package klu.skill7.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import klu.skill7.model.Product;

@Service
public class ProductService {

    List<Product> products = new ArrayList<>();

    public List<Product> getAllProducts(){
        return products;
    }

    public String addProduct(Product product){
        products.add(product);
        return "Product added successfully";
    }

    public Product getProductById(int id){

        for(Product p:products){
            if(p.getId()==id){
                return p;
            }
        }
        return null;
    }

    public String updateProduct(int id,Product newProduct){

        for(Product p:products){

            if(p.getId()==id){

                p.setName(newProduct.getName());
                p.setPrice(newProduct.getPrice());

                return "Product updated successfully";
            }
        }

        return "Product not found";
    }

    public String deleteProduct(int id){

        products.removeIf(p -> p.getId()==id);

        return "Product deleted successfully";
    }
}