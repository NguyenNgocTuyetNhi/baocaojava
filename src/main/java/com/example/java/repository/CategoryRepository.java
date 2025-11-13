package com.example.java.repository;

import com.example.java.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {
    
    Optional<Category> findByName(String name);
    List<Category> findByIsActive(Boolean isActive);
    
    @Query("SELECT c FROM Category c WHERE c.name LIKE %:name%")
    List<Category> findByNameContaining(@Param("name") String name);
    
    @Query("SELECT c FROM Category c WHERE c.description LIKE %:description%")
    List<Category> findByDescriptionContaining(@Param("description") String description);
        List<Category> findByParentIsNull();

    // Lấy danh mục con
    List<Category> findByParentId(Long parentId);
     List<Category> findByParentIdIsNull();
}









