package com.example.productapp.service;

import com.example.productapp.dto.ProductCreateRequest;
import com.example.productapp.dto.ProductResponse;

import java.util.List;

public interface ProductService {

    ProductResponse createProduct(ProductCreateRequest request);

    List<ProductResponse> getAllProducts();

    ProductResponse getProductById(Long id);

    ProductResponse updateProduct(Long id, ProductCreateRequest request);

    void deleteProduct(Long id);
}