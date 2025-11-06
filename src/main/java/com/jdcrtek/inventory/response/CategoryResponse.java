package com.jdcrtek.inventory.response;

import java.util.List;
import com.jdcrtek.inventory.models.Category;

import lombok.Data; 


@Data
public class CategoryResponse {
	private List<Category> category;
}
