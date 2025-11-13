package com.example.java.controller;

import com.example.java.entity.Menu;
import com.example.java.repository.MenuRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/menus")
@CrossOrigin(origins = "*")
public class MenuController {

    @Autowired
    private MenuRepository menuRepository;

    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllMenus() {
        Map<String, Object> response = new HashMap<>();
        
        try {
            List<Menu> menus = menuRepository.findAll();
            response.put("status", "success");
            response.put("data", menus);
            response.put("count", menus.size());
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("status", "error");
            response.put("message", "Failed to fetch menus: " + e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }

    @GetMapping("/active")
    public ResponseEntity<Map<String, Object>> getActiveMenus() {
        Map<String, Object> response = new HashMap<>();
        
        try {
            List<Menu> menus = menuRepository.findActiveMenusOrderByPosition();
            response.put("status", "success");
            response.put("data", menus);
            response.put("count", menus.size());
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("status", "error");
            response.put("message", "Failed to fetch active menus: " + e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getMenuById(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        
        try {
            Optional<Menu> menuOpt = menuRepository.findById(id);
            if (menuOpt.isPresent()) {
                response.put("status", "success");
                response.put("data", menuOpt.get());
                return ResponseEntity.ok(response);
            } else {
                response.put("status", "error");
                response.put("message", "Menu not found");
                return ResponseEntity.status(404).body(response);
            }
        } catch (Exception e) {
            response.put("status", "error");
            response.put("message", "Failed to fetch menu: " + e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> createMenu(@RequestBody Menu menu) {
        Map<String, Object> response = new HashMap<>();
        
        try {
            menu.setCreatedAt(LocalDateTime.now());
            menu.setUpdatedAt(LocalDateTime.now());
            
            Menu savedMenu = menuRepository.save(menu);
            
            response.put("status", "success");
            response.put("message", "Menu created successfully");
            response.put("data", savedMenu);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("status", "error");
            response.put("message", "Failed to create menu: " + e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> updateMenu(@PathVariable Long id, @RequestBody Menu menuData) {
        Map<String, Object> response = new HashMap<>();
        
        try {
            Optional<Menu> menuOpt = menuRepository.findById(id);
            if (menuOpt.isPresent()) {
                Menu menu = menuOpt.get();
                
                menu.setName(menuData.getName());
                menu.setUrl(menuData.getUrl());
                menu.setIcon(menuData.getIcon());
                menu.setPosition(menuData.getPosition());
                menu.setIsActive(menuData.getIsActive());
                menu.setParentId(menuData.getParentId());
                menu.setUpdatedAt(LocalDateTime.now());
                
                Menu updatedMenu = menuRepository.save(menu);
                
                response.put("status", "success");
                response.put("message", "Menu updated successfully");
                response.put("data", updatedMenu);
                return ResponseEntity.ok(response);
            } else {
                response.put("status", "error");
                response.put("message", "Menu not found");
                return ResponseEntity.status(404).body(response);
            }
        } catch (Exception e) {
            response.put("status", "error");
            response.put("message", "Failed to update menu: " + e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deleteMenu(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        
        try {
            if (menuRepository.existsById(id)) {
                menuRepository.deleteById(id);
                response.put("status", "success");
                response.put("message", "Menu deleted successfully");
                return ResponseEntity.ok(response);
            } else {
                response.put("status", "error");
                response.put("message", "Menu not found");
                return ResponseEntity.status(404).body(response);
            }
        } catch (Exception e) {
            response.put("status", "error");
            response.put("message", "Failed to delete menu: " + e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }
    @GetMapping("/tree")
    public ResponseEntity<Map<String, Object>> getMenuTree() {
        Map<String, Object> response = new HashMap<>();

        try {
            // Lấy tất cả menu đang active
            List<Menu> allMenus = menuRepository.findByIsActiveTrueOrderByPositionAsc();

            // Tạo map tạm để tra cứu nhanh theo ID
            Map<Long, Menu> menuMap = new HashMap<>();
            for (Menu menu : allMenus) {
                menuMap.put(menu.getMenuId(), menu);
                // Đảm bảo children không bị null
                if (menu.getChildren() == null) {
                    menu.setChildren(new java.util.ArrayList<>());
                }
            }

            // Duyệt và gắn con vào cha
            for (Menu menu : allMenus) {
                if (menu.getParentId() != null) {
                    Menu parent = menuMap.get(menu.getParentId());
                    if (parent != null) {
                        parent.getChildren().add(menu);
                    }
                }
            }

            // Lấy danh sách menu cha (parent_id == null)
            List<Menu> rootMenus = allMenus.stream()
                    .filter(m -> m.getParentId() == null)
                    .toList();

            response.put("status", "success");
            response.put("data", rootMenus);
            response.put("count", rootMenus.size());
            return ResponseEntity.ok(response);

        } catch (Exception e) {
            response.put("status", "error");
            response.put("message", "Failed to fetch menu tree: " + e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }

}







