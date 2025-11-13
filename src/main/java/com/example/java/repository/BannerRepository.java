package com.example.java.repository;

import com.example.java.entity.Banner;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BannerRepository extends JpaRepository<Banner, Long> {
    
    @Query("SELECT b FROM Banner b WHERE b.isActive = true ORDER BY b.position ASC")
    List<Banner> findActiveBannersOrderByPosition();
    
    List<Banner> findByIsActiveTrueOrderByPositionAsc();
}







