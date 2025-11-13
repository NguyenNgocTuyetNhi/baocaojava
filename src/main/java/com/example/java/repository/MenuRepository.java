package com.example.java.repository;

import com.example.java.entity.Menu;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MenuRepository extends JpaRepository<Menu, Long> {

    // Lấy tất cả menu đang active, sắp xếp theo position
    @Query("SELECT m FROM Menu m WHERE m.isActive = true ORDER BY m.position ASC")
    List<Menu> findActiveMenusOrderByPosition();

    // Cách viết tự động (Spring Data JPA sẽ hiểu)
    List<Menu> findByIsActiveTrueOrderByPositionAsc();

    // Lấy menu cha (parent IS NULL)
    List<Menu> findByParentIsNullAndIsActiveTrueOrderByPositionAsc();

    // Lấy menu con theo ID cha
    List<Menu> findByParent_MenuIdAndIsActiveTrueOrderByPositionAsc(Long parentId);
}
