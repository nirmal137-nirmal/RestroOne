package com.restroone.service;

import com.restroone.dto.MenuItemRequest;
import com.restroone.entity.*;
import com.restroone.repository.*;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class MenuItemService {

	private final MenuItemRepository items;
	private final CategoryRepository categories;

	public MenuItemService(MenuItemRepository items, CategoryRepository categories) {
		this.items = items;
		this.categories = categories;
	}

	public List<MenuItem> getAll() {
		return items.findAll();
	}

	public MenuItem add(MenuItemRequest request) {
		// category dhoondo, na mile to error
		Category category = categories.findById(request.categoryId())
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Category nahi mili"));

		MenuItem item = new MenuItem(); // naya item banao
		item.setName(request.name());
		item.setPrice(request.price());
		item.setVeg(request.veg());
		item.setCategory(category);
		item.setAvailable(true); // naya item hamesha available 
		return items.save(item); // database mein save
	}
}