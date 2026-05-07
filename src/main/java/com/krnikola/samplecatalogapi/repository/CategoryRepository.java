package com.krnikola.samplecatalogapi.repository;

import com.krnikola.samplecatalogapi.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}