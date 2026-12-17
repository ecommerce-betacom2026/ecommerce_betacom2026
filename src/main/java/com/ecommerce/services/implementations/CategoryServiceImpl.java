package com.ecommerce.services.implementations;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.ecommerce.dtos.input.CategoryReq;
import com.ecommerce.dtos.output.CategoryDTO;
import com.ecommerce.exceptions.EcommerceException;
import com.ecommerce.models.Category;
import com.ecommerce.repositories.ICategoryRepository;
import com.ecommerce.services.interfaces.ICategoryServices;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class CategoryServiceImpl implements ICategoryServices {

	private final ICategoryRepository categoryRepository;

	public CategoryDTO create(CategoryReq req) throws Exception {
		log.info("Creazione categoria: {}", req.getName());

		Category category = new Category();
		category.setName(req.getName());

		Category saved = categoryRepository.save(category);
		return toDTO(saved);
	}

	public CategoryDTO update(CategoryReq req) throws Exception {
		log.info("Aggiornamento categoria con id: {}", req.getId());

		Category category = categoryRepository.findById(req.getId()).orElseThrow();
		category.setName(req.getName());

		Category updated = categoryRepository.save(category);
		return toDTO(updated);
	}

	public void delete(Integer id) throws Exception {
		
		Category category = categoryRepository.findById(id)
				.orElseThrow(() -> new EcommerceException("Categoria non trovata"));
		
		
		 if (!category.getProducts().isEmpty()) {
	        throw new EcommerceException(
	                "Impossibile eliminare una categoria con prodotti associati");
		 }
		 
		 if (Boolean.FALSE.equals(category.getActive())) {
			 throw new EcommerceException("Categoria già disattivata");
		 }
		 
		 category.setActive(false); //soft delete
	}

	public CategoryDTO findById(Integer id) throws Exception {
		log.info("Ricerca categoria con id: {}", id);
		Category category = categoryRepository.findById(id).orElseThrow();
		return toDTO(category);
	}

	public List<CategoryDTO> findAll() throws Exception {
		log.info("Recupero tutte le categorie");
		List<Category> list = categoryRepository.findByActiveTrue();
		List<CategoryDTO> result = new ArrayList<>();

		for (Category c : list) {
			result.add(toDTO(c));
		}

		return result;
	}

	//mapper
	private CategoryDTO toDTO(Category category) {
		CategoryDTO dto = new CategoryDTO();
		dto.setId(category.getId());
		dto.setName(category.getName());
		return dto;
	}
}