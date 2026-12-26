package com.restroone.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.restroone.entity.Category;
import com.restroone.repository.CategoryRepository;

@Service // ye business layer hai
public class CategoryService {

	private final CategoryRepository repository;
	

	// Spring khud object deta hai
	public CategoryService(CategoryRepository repository) {

		this.repository = repository;
	}

	
	// saari categories lao
	public List<Category> getAll() {
		return repository.findAll();

	}

	// nayi category save karo
	public Category add(Category category) {

		return repository.save(category);
	}
}
