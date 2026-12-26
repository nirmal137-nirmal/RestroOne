package com.restroone.controller;

import com.restroone.dto.MenuItemRequest;
import com.restroone.entity.MenuItem;
import com.restroone.service.MenuItemService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/menu-items")
public class MenuItemController {

	private final MenuItemService service;

	public MenuItemController(MenuItemService service) {
		this.service = service;
	}

	@GetMapping
	public List<MenuItem> getAll() {
		return service.getAll();
	}

	@PostMapping
	public MenuItem add(@Valid @RequestBody MenuItemRequest request) {
		return service.add(request);
	}
}