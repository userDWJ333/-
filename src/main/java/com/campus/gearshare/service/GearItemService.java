package com.campus.gearshare.service;

import com.campus.gearshare.entity.GearItem;
import com.campus.gearshare.repository.GearItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class GearItemService {

    @Autowired
    private GearItemRepository repository;

    public List<GearItem> findAll() {
        return repository.findAll();
    }

    public List<GearItem> findAvailable() {
        return repository.findByStatusOrderByCreateTimeDesc("可借用");
    }

    public Optional<GearItem> findById(Long id) {
        return repository.findById(id);
    }

    public GearItem save(GearItem item) {
        return repository.save(item);
    }

    public void deleteById(Long id) {
        repository.deleteById(id);
    }

    public List<GearItem> searchByName(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return findAll();
        }
        return repository.findByNameContainingIgnoreCaseOrderByCreateTimeDesc(keyword.trim());
    }
}
