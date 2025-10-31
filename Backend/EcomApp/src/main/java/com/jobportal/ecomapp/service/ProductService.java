package com.jobportal.ecomapp.service;

import com.jobportal.ecomapp.Model.Product;
import com.jobportal.ecomapp.repo.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
public class ProductService {

    @Autowired
    ProductRepo productRepo;


    public List<Product> getAllProducts() {
        return productRepo.findAll();
    }

    public Product getProductById(int id) {
        return productRepo.findById(id).orElse(null);
    }

    public Product addProduct(Product product, MultipartFile img) throws IOException {
        product.setImageName(img.getOriginalFilename());
        product.setImageType(img.getContentType());
        product.setImageData(img.getBytes());
        return productRepo.save(product);
    }

    public Product updateProduct(Product product, MultipartFile img) throws IOException {
        product.setImageName(img.getOriginalFilename());
        product.setImageType(img.getContentType());
        product.setImageData(img.getBytes());
        return productRepo.save(product);
    }

    public void deleteProduct(int id) {
        productRepo.deleteById(id);
    }

    public List<Product> searchProduct(String keyword) {
        return productRepo.searchProduct(keyword);
    }
}
