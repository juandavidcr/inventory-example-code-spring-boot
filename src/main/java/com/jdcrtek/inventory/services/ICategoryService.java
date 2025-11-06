package com.jdcrtek.inventory.services;

import org.springframework.http.ResponseEntity;

import com.jdcrtek.inventory.response.CategoryResponseREST;

public interface ICategoryService {
	public ResponseEntity<CategoryResponseREST> search();
	public ResponseEntity<CategoryResponseREST> searchById(Long id);
}
