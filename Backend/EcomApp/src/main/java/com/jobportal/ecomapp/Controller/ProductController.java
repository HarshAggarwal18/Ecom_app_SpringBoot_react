package com.jobportal.ecomapp.Controller;

import com.jobportal.ecomapp.Model.Product;
import com.jobportal.ecomapp.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class ProductController {

    @Autowired
    ProductService productService;

    @GetMapping("/products")
    public ResponseEntity<List<Product>> getProducts(){
        return new ResponseEntity<>(productService.getAllProducts(), HttpStatusCode.valueOf(200)) ;
    }

    @GetMapping("/product/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable int id){
        Product product = productService.getProductById(id);
        if(product != null)
            return new ResponseEntity<>(product, HttpStatus.valueOf(200));
        return  new ResponseEntity<>(HttpStatus.valueOf(404));
    }

    @GetMapping("/product/{id}/image")
    public ResponseEntity<byte[]> getImage(@PathVariable int id){
        Product product = productService.getProductById(id);
        return  new ResponseEntity<>(product.getImageData(),HttpStatus.OK);
    }

    @PostMapping("/product")
    public ResponseEntity<?> addProduct(@RequestPart Product product, @RequestPart MultipartFile imageFile) throws IOException {
//        Product res = productService.addProduct(product,img);
//        return new ResponseEntity<>(product,HttpStatus.CREATED);
        Product savedProduct = null;
        try{
            savedProduct = productService.addProduct(product,imageFile);
            System.out.println("Image and Data Added");
            return new ResponseEntity<>(savedProduct,HttpStatus.CREATED);
        }catch (IOException e){
            System.out.println("not------------ Added");
            return new ResponseEntity<>(HttpStatus.valueOf(500));
        }
    }
    @PutMapping("/product/{id}")
    public ResponseEntity<?> updateProduct(@PathVariable int id,@RequestPart Product product, @RequestPart MultipartFile imageFile) throws IOException {
//        Product res = productService.addProduct(product,img);
//        return new ResponseEntity<>(product,HttpStatus.CREATED);
        Product updateProduct = null;
        try{
            updateProduct = productService.updateProduct(product,imageFile);
//            System.out.println("Image and Data Added");
            return new ResponseEntity<>("updated",HttpStatus.CREATED);
        }catch (IOException e){
//            System.out.println("not------------ Added");
            return new ResponseEntity<>(HttpStatus.valueOf(500));
        }
    }

    @DeleteMapping("/product/{id}")
    public ResponseEntity<?> deleteProduct(@PathVariable int id){
        Product product = productService.getProductById(id);
        if(product == null)
            return new ResponseEntity<>("not Founded", HttpStatus.valueOf(404));
        else {
            productService.deleteProduct(id);
            return new ResponseEntity<>("Founded", HttpStatus.valueOf(200));
        }
    }

    @GetMapping("/products/search")
    public ResponseEntity<List<Product>> searchProduct(@RequestParam String keyword){
        List<Product> searchedProduct = productService.searchProduct(keyword);
        return new ResponseEntity<>(searchedProduct,HttpStatus.OK);
    }

}
