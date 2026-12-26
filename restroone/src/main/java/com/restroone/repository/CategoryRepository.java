package com.restroone.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.restroone.entity.Category;

@Repository   //ye data access layer hai
public interface CategoryRepository extends JpaRepository<Category, Long> {

	// save, findAll, delete jaise methods free mein milte h

}
