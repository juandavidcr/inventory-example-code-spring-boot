package com.jdcrtek.inventory.dao;

import org.springframework.data.repository.CrudRepository;

import com.jdcrtek.inventory.models.Category;

public interface ICategoryDAO extends CrudRepository<Category, Long>{

}
