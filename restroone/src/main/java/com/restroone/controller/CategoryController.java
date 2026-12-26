package com.restroone.controller;

import com.restroone.entity.Category;
import com.restroone.service.CategoryService;
import java.util.List;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/categories") // is class ka address
public class CategoryController {

	private final CategoryService service;

	public CategoryController(CategoryService service) {
		this.service = service;
	}

	@GetMapping // data ko get krne ke liye dekhane ke liye
	public List<Category> getAll() {
		return service.getAll();
	}

	@PostMapping // data ko add krne ke liye
	public Category add(@Valid @RequestBody Category category)  { // JSON se object banta hai
		return service.add(category);
	}
}