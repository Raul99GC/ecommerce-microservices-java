package com.app.rcg.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.app.rcg.dto.ProductRequest;
import com.app.rcg.dto.ProductResponse;
import com.app.rcg.model.Product;
import com.app.rcg.repository.ProductRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    public ProductResponse createProduct(ProductRequest request) {
        Product product = new Product();
        product.setActive(true);
        updateProductFromRequest(product, request);
        System.out.println("product: " + product);
        productRepository.save(product);
        return mapToProductResponse(product);
    }

    public ProductResponse updateProduct(ProductRequest request, Long id) {
        Product product = productRepository.findById(id).orElseThrow(() -> new RuntimeException("Product not found: " + id));
        updateProductFromRequest(product, request);
        productRepository.save(product);
        return mapToProductResponse(product);
    }

    public List<ProductResponse> getAllProducts() {
        return productRepository.findByActiveTrue().stream().map(this::mapToProductResponse).toList();
    }

    public ProductResponse getProductById(Long id) {
        return mapToProductResponse(productRepository.findById(id).orElseThrow(() -> new RuntimeException("Product not found: " + id)));
    }

    public boolean deleteProduct(Long id) {

        return productRepository.findById(id)
                .map(product -> {

                    if(!product.getActive()) return false;

                    product.setActive(false);
                    productRepository.save(product);
                    return true;
                })
                .orElse(false);
                
    }

    public List<ProductResponse> searchProducts(String keyword) {
        return productRepository.findByActiveTrue().stream()
                .filter(product -> product.getName().toLowerCase().contains(keyword.toLowerCase()))
                .map(this::mapToProductResponse)
                .toList();
    }

    private void updateProductFromRequest(Product product, ProductRequest request) {

        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setPrice(request.getPrice());
        product.setStockQuantity(request.getStockQuantity());
        product.setCategory(request.getCategory());
        product.setImageUrl(request.getImageUrl());
    }

    public ProductResponse mapToProductResponse(Product productSaved) {
        ProductResponse response = new ProductResponse();
        response.setId(productSaved.getId());
        response.setName(productSaved.getName());
        response.setDescription(productSaved.getDescription());
        response.setPrice(productSaved.getPrice());
        response.setStockQuantity(productSaved.getStockQuantity());
        response.setCategory(productSaved.getCategory());
        response.setImageUrl(productSaved.getImageUrl());
        response.setActive(productSaved.getActive());
        return response;
    }
}
