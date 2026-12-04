package com.ktu.mydb.repository;

import com.ktu.mydb.entity.Products;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductsRepository extends JpaRepository<Products, Integer>{
}
