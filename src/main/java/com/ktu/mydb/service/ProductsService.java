package com.ktu.mydb.service;

import com.ktu.mydb.entity.Products;
import com.ktu.mydb.repository.ProductsRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class ProductsService {
    private final ProductsRepository productsRepository;

    public ProductsService(ProductsRepository productsRepository){
        this.productsRepository = productsRepository;
    }
    public List<Products> getAllProducts(){ return productsRepository.findAll(); }
    public Optional<Products> getProductsById(Integer id) { return productsRepository.findById(id); }
    public Products saveProducts(Products products){
        if (products.getPrice() == null ||
            products.getPrice().compareTo(BigDecimal.ZERO) < 0){
            throw new IllegalArgumentException("Fiyat 0'dan küçük veya null olamaz");
        }
        return productsRepository.save(products);
    }
}
