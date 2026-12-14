package com.campus.gearshare.repository;

import com.campus.gearshare.entity.GearItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GearItemRepository extends JpaRepository<GearItem, Long> {

    List<GearItem> findByStatusOrderByCreateTimeDesc(String status);

    List<GearItem> findByCategoryOrderByCreateTimeDesc(String category);

    List<GearItem> findByNameContainingIgnoreCaseOrderByCreateTimeDesc(String name);
}
