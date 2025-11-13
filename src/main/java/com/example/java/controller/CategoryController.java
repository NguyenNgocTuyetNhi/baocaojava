package com.example.java.controller;

import com.example.java.entity.Category;
import com.example.java.repository.CategoryRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/categories")
@CrossOrigin(origins = "*")
public class CategoryController {

    private final CategoryRepository categoryRepository;

    public CategoryController(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    // 🔹 Lấy tất cả danh mục cha + danh mục con (phân cấp)
    @GetMapping("/tree")
    public List<Category> getCategoryTree() {
        // Lấy danh mục cha (parent_id IS NULL)
        List<Category> parents = categoryRepository.findByParentIsNull();

        // Nhờ quan hệ OneToMany (children) trong Entity mà khi trả JSON sẽ tự kèm các menu con
        return parents;
    }

    // 🔹 Lấy tất cả danh mục (phẳng)
    @GetMapping
    public List<Category> getAll() {
        return categoryRepository.findAll();
    }

    // 🔹 Tạo danh mục
    @PostMapping
    public Category create(@RequestBody Category category) {
        category.setId(null);
        return categoryRepository.save(category);
    }

    // 🔹 Cập nhật danh mục
    @PutMapping("/{id}")
    public Category update(@PathVariable Long id, @RequestBody Category category) {
        category.setId(id);
        return categoryRepository.save(category);
    }

    // 🔹 Xóa danh mục
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        categoryRepository.deleteById(id);
    }

    // 🔹 Tìm theo tên (chính xác)
    @GetMapping("/by-name/{name}")
    public Category findByName(@PathVariable String name) {
        return categoryRepository.findByName(name).orElse(null);
    }
}
