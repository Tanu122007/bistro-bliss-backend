package com.bistrobliss.service;
import com.bistrobliss.entity.MenuItem;
import java.util.List;

public interface MenuService {
    List<MenuItem> getAllMenuItems();
    MenuItem getMenuItemById(Long id);
    MenuItem createMenuItem(MenuItem menuItem);
    MenuItem updateMenuItem(Long id, MenuItem menuItemDetails);
    void deleteMenuItem(Long id);
}
