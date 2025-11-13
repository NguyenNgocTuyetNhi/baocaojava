package com.example.java.controller;

import com.example.java.entity.Product;
import com.example.java.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "*")
public class ProductController {

    @Autowired
    private ProductRepository productRepository;

    // ✅ Lấy tất cả sản phẩm
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllProducts() {
        Map<String, Object> response = new HashMap<>();
        try {
            List<Product> products = productRepository.findAll();

            // Không cho hiển thị giảm giá âm
            products.forEach(p -> {
                if (p.getDiscount() != null && p.getDiscount() < 0) {
                    p.setDiscount(0.0);
                }
            });

            response.put("status", "success");
            response.put("data", products);
            response.put("count", products.size());
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("status", "error");
            response.put("message", "Failed to fetch products: " + e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }

    // ✅ Lấy sản phẩm theo ID
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getProductById(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            Optional<Product> productOpt = productRepository.findById(id);
            if (productOpt.isPresent()) {
                response.put("status", "success");
                response.put("data", productOpt.get());
                return ResponseEntity.ok(response);
            } else {
                response.put("status", "error");
                response.put("message", "Product not found");
                return ResponseEntity.status(404).body(response);
            }
        } catch (Exception e) {
            response.put("status", "error");
            response.put("message", "Failed to fetch product: " + e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }

    // ✅ Lấy theo category
    @GetMapping("/category/{categoryId}")
    public ResponseEntity<Map<String, Object>> getProductsByCategory(@PathVariable Long categoryId) {
        Map<String, Object> response = new HashMap<>();
        try {
            List<Product> products = productRepository.findByCategoryId(categoryId);
            response.put("status", "success");
            response.put("data", products);
            response.put("count", products.size());
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("status", "error");
            response.put("message", "Failed to fetch products: " + e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }

    // ✅ Lấy theo brand
    @GetMapping("/brand/{brandId}")
    public ResponseEntity<Map<String, Object>> getProductsByBrand(@PathVariable Long brandId) {
        Map<String, Object> response = new HashMap<>();
        try {
            List<Product> products = productRepository.findByBrandId(brandId);
            response.put("status", "success");
            response.put("data", products);
            response.put("count", products.size());
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("status", "error");
            response.put("message", "Failed to fetch products: " + e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }

    // ✅ Tìm kiếm
    @GetMapping("/search")
    public ResponseEntity<Map<String, Object>> searchProducts(@RequestParam String keyword) {
        Map<String, Object> response = new HashMap<>();
        try {
            List<Product> products = productRepository.findByKeyword(keyword);
            response.put("status", "success");
            response.put("data", products);
            response.put("count", products.size());
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("status", "error");
            response.put("message", "Failed to search products: " + e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }

    // ✅ Bộ lọc
    @GetMapping("/filter")
    public ResponseEntity<Map<String, Object>> filterProducts(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) Double minPrice,
            @RequestParam(required = false) Double maxPrice,
            @RequestParam(required = false) String sortBy) {

        Map<String, Object> response = new HashMap<>();

        try {
            List<Product> products = productRepository.findAll();

            if (name != null && !name.trim().isEmpty()) {
                products = products.stream()
                        .filter(p -> p.getProductName() != null &&
                                p.getProductName().toLowerCase().contains(name.toLowerCase()))
                        .collect(Collectors.toList());
            }

            if (minPrice != null) {
                products = products.stream()
                        .filter(p -> {
                            Double price = p.getSpecialPrice() != null ? p.getSpecialPrice() : p.getPrice();
                            return price != null && price >= minPrice;
                        })
                        .collect(Collectors.toList());
            }

            if (maxPrice != null) {
                products = products.stream()
                        .filter(p -> {
                            Double price = p.getSpecialPrice() != null ? p.getSpecialPrice() : p.getPrice();
                            return price != null && price <= maxPrice;
                        })
                        .collect(Collectors.toList());
            }

            if (sortBy != null) {
                switch (sortBy) {
                    case "name-asc" -> products.sort(Comparator.comparing(p -> Optional.ofNullable(p.getProductName()).orElse("")));
                    case "name-desc" -> products.sort((a, b) -> Optional.ofNullable(b.getProductName()).orElse("")
                            .compareToIgnoreCase(Optional.ofNullable(a.getProductName()).orElse("")));
                    case "price-asc" -> products.sort(Comparator.comparing(p -> Optional.ofNullable(
                            p.getSpecialPrice() != null ? p.getSpecialPrice() : p.getPrice()).orElse(0.0)));
                    case "price-desc" -> products.sort((a, b) -> Optional.ofNullable(
                            b.getSpecialPrice() != null ? b.getSpecialPrice() : b.getPrice()).orElse(0.0)
                            .compareTo(Optional.ofNullable(
                                    a.getSpecialPrice() != null ? a.getSpecialPrice() : a.getPrice()).orElse(0.0)));
                }
            }

            response.put("status", "success");
            response.put("data", products);
            response.put("count", products.size());
            return ResponseEntity.ok(response);

        } catch (Exception e) {
            response.put("status", "error");
            response.put("message", "Failed to filter products: " + e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }

    // ✅ Thêm sản phẩm
    @PostMapping
    public ResponseEntity<Map<String, Object>> createProduct(@RequestBody Product product) {
        Map<String, Object> response = new HashMap<>();
        try {
            if (product.getPrice() != null && product.getPrice() < 0) {
                response.put("status", "error");
                response.put("message", "Giá sản phẩm không được âm");
                return ResponseEntity.badRequest().body(response);
            }

            if (product.getSpecialPrice() != null && product.getSpecialPrice() < 0) {
                response.put("status", "error");
                response.put("message", "Giá khuyến mãi không được âm");
                return ResponseEntity.badRequest().body(response);
            }

            if (product.getDiscount() != null) {
                if (product.getDiscount() < 0) {
                    response.put("status", "error");
                    response.put("message", "Giảm giá không được âm");
                    return ResponseEntity.badRequest().body(response);
                } else if (product.getDiscount() > 100) {
                    response.put("status", "error");
                    response.put("message", "Giảm giá không được vượt quá 100%");
                    return ResponseEntity.badRequest().body(response);
                }
            }

            product.setProductId(null);
            Product savedProduct = productRepository.save(product);
            response.put("status", "success");
            response.put("message", "Thêm sản phẩm thành công");
            response.put("data", savedProduct);
            return ResponseEntity.ok(response);

        } catch (Exception e) {
            response.put("status", "error");
            response.put("message", "Lỗi khi thêm sản phẩm: " + e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }

    // ✅ Cập nhật sản phẩm
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> updateProduct(@PathVariable Long id, @RequestBody Product product) {
        Map<String, Object> response = new HashMap<>();
        try {
            Optional<Product> productOpt = productRepository.findById(id);
            if (productOpt.isPresent()) {
                Product existingProduct = productOpt.get();

                if (product.getPrice() != null && product.getPrice() < 0) {
                    response.put("status", "error");
                    response.put("message", "Giá sản phẩm không được âm");
                    return ResponseEntity.badRequest().body(response);
                }

                if (product.getSpecialPrice() != null && product.getSpecialPrice() < 0) {
                    response.put("status", "error");
                    response.put("message", "Giá khuyến mãi không được âm");
                    return ResponseEntity.badRequest().body(response);
                }

                if (product.getDiscount() != null) {
                    if (product.getDiscount() < 0) {
                        response.put("status", "error");
                        response.put("message", "Giảm giá không được âm");
                        return ResponseEntity.badRequest().body(response);
                    } else if (product.getDiscount() > 100) {
                        response.put("status", "error");
                        response.put("message", "Giảm giá không được vượt quá 100%");
                        return ResponseEntity.badRequest().body(response);
                    }
                }

                existingProduct.setProductName(product.getProductName());
                existingProduct.setDescription(product.getDescription());
                existingProduct.setPrice(product.getPrice());
                existingProduct.setSpecialPrice(product.getSpecialPrice());
                existingProduct.setDiscount(product.getDiscount());
                existingProduct.setQuantity(product.getQuantity());
                existingProduct.setImage(product.getImage());
                existingProduct.setCategoryId(product.getCategoryId());
                existingProduct.setBrandId(product.getBrandId());

                Product updatedProduct = productRepository.save(existingProduct);
                response.put("status", "success");
                response.put("message", "Cập nhật sản phẩm thành công");
                response.put("data", updatedProduct);
                return ResponseEntity.ok(response);
            } else {
                response.put("status", "error");
                response.put("message", "Không tìm thấy sản phẩm");
                return ResponseEntity.status(404).body(response);
            }
        } catch (Exception e) {
            response.put("status", "error");
            response.put("message", "Lỗi khi cập nhật sản phẩm: " + e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }

    // ✅ Xóa sản phẩm
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deleteProduct(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            if (productRepository.existsById(id)) {
                productRepository.deleteById(id);
                response.put("status", "success");
                response.put("message", "Xóa sản phẩm thành công");
                return ResponseEntity.ok(response);
            } else {
                response.put("status", "error");
                response.put("message", "Không tìm thấy sản phẩm");
                return ResponseEntity.status(404).body(response);
            }
        } catch (Exception e) {
            response.put("status", "error");
            response.put("message", "Lỗi khi xóa sản phẩm: " + e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }
}
