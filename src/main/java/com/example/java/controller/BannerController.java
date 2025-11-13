package com.example.java.controller;

import com.example.java.entity.Banner;
import com.example.java.repository.BannerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/banners")
@CrossOrigin(origins = "*")
public class BannerController {

    @Autowired
    private BannerRepository bannerRepository;

    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllBanners() {
        Map<String, Object> response = new HashMap<>();
        
        try {
            List<Banner> banners = bannerRepository.findAll();
            response.put("status", "success");
            response.put("data", banners);
            response.put("count", banners.size());
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("status", "error");
            response.put("message", "Failed to fetch banners: " + e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }

    @GetMapping("/active")
    public ResponseEntity<Map<String, Object>> getActiveBanners() {
        Map<String, Object> response = new HashMap<>();
        
        try {
            List<Banner> banners = bannerRepository.findActiveBannersOrderByPosition();
            response.put("status", "success");
            response.put("data", banners);
            response.put("count", banners.size());
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("status", "error");
            response.put("message", "Failed to fetch active banners: " + e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getBannerById(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        
        try {
            Optional<Banner> bannerOpt = bannerRepository.findById(id);
            if (bannerOpt.isPresent()) {
                response.put("status", "success");
                response.put("data", bannerOpt.get());
                return ResponseEntity.ok(response);
            } else {
                response.put("status", "error");
                response.put("message", "Banner not found");
                return ResponseEntity.status(404).body(response);
            }
        } catch (Exception e) {
            response.put("status", "error");
            response.put("message", "Failed to fetch banner: " + e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> createBanner(@RequestBody Banner banner) {
        Map<String, Object> response = new HashMap<>();
        
        try {
            banner.setCreatedAt(LocalDateTime.now());
            banner.setUpdatedAt(LocalDateTime.now());
            
            Banner savedBanner = bannerRepository.save(banner);
            
            response.put("status", "success");
            response.put("message", "Banner created successfully");
            response.put("data", savedBanner);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            response.put("status", "error");
            response.put("message", "Failed to create banner: " + e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> updateBanner(@PathVariable Long id, @RequestBody Banner bannerData) {
        Map<String, Object> response = new HashMap<>();
        
        try {
            Optional<Banner> bannerOpt = bannerRepository.findById(id);
            if (bannerOpt.isPresent()) {
                Banner banner = bannerOpt.get();
                
                banner.setTitle(bannerData.getTitle());
                banner.setDescription(bannerData.getDescription());
                banner.setImageUrl(bannerData.getImageUrl());
                banner.setLinkUrl(bannerData.getLinkUrl());
                banner.setPosition(bannerData.getPosition());
                banner.setIsActive(bannerData.getIsActive());
                banner.setUpdatedAt(LocalDateTime.now());
                
                Banner updatedBanner = bannerRepository.save(banner);
                
                response.put("status", "success");
                response.put("message", "Banner updated successfully");
                response.put("data", updatedBanner);
                return ResponseEntity.ok(response);
            } else {
                response.put("status", "error");
                response.put("message", "Banner not found");
                return ResponseEntity.status(404).body(response);
            }
        } catch (Exception e) {
            response.put("status", "error");
            response.put("message", "Failed to update banner: " + e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deleteBanner(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        
        try {
            if (bannerRepository.existsById(id)) {
                bannerRepository.deleteById(id);
                response.put("status", "success");
                response.put("message", "Banner deleted successfully");
                return ResponseEntity.ok(response);
            } else {
                response.put("status", "error");
                response.put("message", "Banner not found");
                return ResponseEntity.status(404).body(response);
            }
        } catch (Exception e) {
            response.put("status", "error");
            response.put("message", "Failed to delete banner: " + e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }
}







