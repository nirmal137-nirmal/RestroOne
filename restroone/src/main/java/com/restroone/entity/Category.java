package com.restroone.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import jakarta.validation.constraints.NotBlank;

@Entity // is class ki table banegi
@Table(name = "categories") // table ka naam
public class Category {

	@Id // primary key
	@GeneratedValue(strategy = GenerationType.IDENTITY) // id 1, 2, 3 Auto Increment or Next PK
	private long id;

	@NotBlank(message = "Insert Category Name")
	private String name; // category ka naam

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

}
