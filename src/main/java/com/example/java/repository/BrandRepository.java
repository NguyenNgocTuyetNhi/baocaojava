package com.example.java.repository;

import com.example.java.entity.Brand;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BrandRepository extends JpaRepository<Brand, Long> {
    
    Optional<Brand> findByName(String name);
    
    List<Brand> findByIsActive(Boolean isActive);
    
    @Query("SELECT b FROM Brand b WHERE b.name LIKE %:name%")
    List<Brand> findByNameContaining(@Param("name") String name);
    
    @Query("SELECT b FROM Brand b WHERE b.description LIKE %:description%")
    List<Brand> findByDescriptionContaining(@Param("description") String description);
}









