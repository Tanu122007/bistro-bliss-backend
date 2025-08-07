package com.bistrobliss.service.impl;

import com.bistrobliss.entity.MenuItem;
import com.repository.MenuItemRepository;
import com.bistrobliss.service.MenuService;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class MenuServiceImpl implements MenuService {
    
    private final MenuItemRepository menuItemRepository;

    public MenuServiceImpl(MenuItemRepository menuItemRepository) {
        this.menuItemRepository = menuItemRepository;
    }

    @Override
    public List<MenuItem> getAllMenuItems() {
        return menuItemRepository.findAll();
    }
    
    @Override
    public MenuItem getMenuItemById(Long id) {
        return menuItemRepository.findById(id).orElse(null);
    }
    
    @Override
    public MenuItem createMenuItem(MenuItem menuItem) {
        return menuItemRepository.save(menuItem);
    }
    
    @Override
    public MenuItem updateMenuItem(Long id, MenuItem menuItemDetails) {
        Optional<MenuItem> existingMenuItem = menuItemRepository.findById(id);
        if (existingMenuItem.isPresent()) {
            MenuItem updatedMenuItem = existingMenuItem.get();
            // These getters are now available due to the @Data annotation in MenuItem.java
            updatedMenuItem.setItemName(menuItemDetails.getItemName());
            updatedMenuItem.setPrice(menuItemDetails.getPrice());
            updatedMenuItem.setDescription(menuItemDetails.getDescription());
            return menuItemRepository.save(updatedMenuItem);
        }
        return null;
    }
    
    @Override
    public void deleteMenuItem(Long id) {
        menuItemRepository.deleteById(id);
    }
}