package com.sanjaycodes.product_service.service;

import com.sanjaycodes.product_service.entity.Product;
import com.sanjaycodes.product_service.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    @Autowired
    ProductRepository productRepository;

    public Product saveProduct(Product product) {
        return productRepository.save(product);
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Optional<Product> getProductById(Long id) {
        return productRepository.findById(id);
    }

    public Product updateProduct(Long id, Product product) {
        Optional<Product> oldProductResponse = productRepository.findById(id);
        if (oldProductResponse.isPresent()) {
            Product oldProduct = oldProductResponse.get();
            oldProduct.setName(product.getName());
            oldProduct.setDescription(product.getDescription());
            oldProduct.setPrice(product.getPrice());
            oldProduct.setQuantity(product.getQuantity());
            return productRepository.save(oldProduct);
        }
        return null;
    }

    public boolean deleteProduct(Long id) {
        Optional<Product> product = productRepository.findById(id);
        if(product.isPresent()){
            productRepository.deleteById(id);
            return  true;
        }
        return false;
    }

    public Product updateProductStock(Long id, int qty) {
        Optional<Product> oldProductResponse = productRepository.findById(id);
        if (oldProductResponse.isPresent()) {
            Product oldProduct = oldProductResponse.get();
            oldProduct.setQuantity(oldProduct.getQuantity()-qty);
            return productRepository.save(oldProduct);
        }
        return null;
    }
}
