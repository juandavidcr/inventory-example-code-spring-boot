package com.jdcrtek.inventory.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.jdcrtek.inventory.dao.ICategoryDAO;
import com.jdcrtek.inventory.models.Category;
import com.jdcrtek.inventory.response.CategoryResponseREST;

@Service
public class CategoryServiceImpl implements ICategoryService{

	@Autowired
	private ICategoryDAO categoryDao;
	
	@Override
	@Transactional(readOnly = true)
	public ResponseEntity<CategoryResponseREST> search() {
		CategoryResponseREST response = new CategoryResponseREST();
		try {
			List<Category> category = (List<Category>) categoryDao.findAll();
			response.getCategoryResponse().setCategory(category);
			response.setMetadata("Respuesta: ok", "00", "Respuesta Existosa");
		} catch (Exception e) {
			response.setMetadata("Respuesta: No ok", "-1", "Error al consultar");
			e.getStackTrace();
			return new ResponseEntity<CategoryResponseREST>(response,HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return new ResponseEntity<CategoryResponseREST>(response,HttpStatus.OK);
		
	}

	@Override
	public ResponseEntity<CategoryResponseREST> searchById(Long id) {
		CategoryResponseREST response = new CategoryResponseREST();
		List<Category> list = new ArrayList<>();
		try {
			Optional<Category> category =categoryDao.findById(id);
			if(category.isPresent()) {
				list.add(category.get());
				response.getCategoryResponse().setCategory(list);
				response.setMetadata("respuesta ok ", "00", "Categoria encontrada");
			}else {
				response.setMetadata("Respuesta: No ok", "-1", "Error Categoria No encontrada");
			
				return new ResponseEntity<CategoryResponseREST>(response,HttpStatus.NOT_FOUND);
			}
		} catch (Exception e) {
			response.setMetadata("Respuesta: No ok", "-1", "Error al consultar por id");
			e.getStackTrace();
			return new ResponseEntity<CategoryResponseREST>(response,HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return new ResponseEntity<CategoryResponseREST>(response,HttpStatus.OK);
	}

}
