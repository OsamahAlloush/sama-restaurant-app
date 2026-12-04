package se.osamah.samarestaurant.service;

import org.springframework.stereotype.Service;
import se.osamah.samarestaurant.exception.ResourceNotFoundException;
import se.osamah.samarestaurant.model.MenuCategory;
import se.osamah.samarestaurant.model.MenuItem;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class MenuService {

    private final Map<Long, MenuItem> items = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(0);

    public MenuService() {
        create(new MenuItem(null, "Hummus Plate", MenuCategory.STARTER, 55.0, true));
        create(new MenuItem(null, "Sama Mixed Grill", MenuCategory.MAIN_COURSE, 179.0, true));
        create(new MenuItem(null, "Baklava & Ice Cream", MenuCategory.DESSERT, 69.0, true));
        create(new MenuItem(null, "Mint Lemonade", MenuCategory.DRINK, 39.0, true));
    }

    public List<MenuItem> findAll() {
        return new ArrayList<>(items.values());
    }

    public MenuItem findById(Long id) {
        MenuItem item = items.get(id);
        if (item == null) {
            throw new ResourceNotFoundException("Menu item not found with id: " + id);
        }
        return item;
    }

    public MenuItem create(MenuItem item) {
        Long id = idGenerator.incrementAndGet();
        MenuItem toSave = new MenuItem(
                id,
                item.getName(),
                item.getCategory(),
                item.getPrice(),
                item.isAvailable()
        );
        items.put(id, toSave);
        return toSave;
    }

    public MenuItem update(Long id, MenuItem updated) {
        MenuItem existing = findById(id);
        existing.setName(updated.getName());
        existing.setCategory(updated.getCategory());
        existing.setPrice(updated.getPrice());
        existing.setAvailable(updated.isAvailable());
        return existing;
    }

    public void delete(Long id) {
        findById(id);
        items.remove(id);
    }
}