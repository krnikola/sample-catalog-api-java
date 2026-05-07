package com.krnikola.samplecatalogapi.repository;

import com.krnikola.samplecatalogapi.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}