package com.ecommerce.services.implementations;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Service;

import com.ecommerce.dtos.input.ProductReq;
import com.ecommerce.dtos.input.ProductSearchReq;
import com.ecommerce.dtos.output.ProductDTO;
import com.ecommerce.exceptions.EcommerceException;
import com.ecommerce.mappers.ProductMap;
import com.ecommerce.models.Category;
import com.ecommerce.models.Product;
import com.ecommerce.repositories.ICategoryRepository;
import com.ecommerce.repositories.IProductRepository;
import com.ecommerce.services.interfaces.IProductServices;
import com.ecommerce.services.specifications.ProductSpecifications;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProductServiceImpl implements IProductServices {
	
	private final IProductRepository productR;
	private final ICategoryRepository categoryR;
	
	@Override
	@Transactional
	public ProductDTO create(ProductReq req) throws Exception {
		Product product = new Product();
		
		Category category = categoryR.findById(req.getCategoryID())
				.orElseThrow(() -> new EcommerceException("Categoria non trovata"));
		
		product.setName(req.getName());
	    product.setDescription(req.getDescription());
	    product.setPrice(req.getPrice());
	    product.setProductStock(req.getProductStock());
	    product.setCategory(category);	
	    
	    Product savedProduct = productR.save(product);
	    
	    return ProductMap.buildProductDto(savedProduct);
	}

	@Override
	@Transactional
	public ProductDTO update(ProductReq req) throws Exception {
		Product product = productR.findById(req.getId())
		        .orElseThrow(() -> new EcommerceException("Prodotto non trovato"));

		    Category category = categoryR.findById(req.getCategoryID())
		        .orElseThrow(() -> new EcommerceException("Categoria non trovata"));

		    product.setName(req.getName());
		    product.setDescription(req.getDescription());
		    product.setPrice(req.getPrice());
		    product.setProductStock(req.getProductStock());
		    product.setCategory(category);

		    Product updated = productR.save(product);

		    return ProductMap.buildProductDto(updated);
	}

	@Override
	@Transactional
	public void delete(Integer id) throws Exception {
		Product product = productR.findById(id)
	        .orElseThrow(() -> new EcommerceException("Prodotto non trovato"));
		
		product.setActive(false); //soft delete
		productR.save(product);
		
	}

	@Override
	@Transactional
	public List<ProductDTO> search(String name, String description, Integer categoryID, BigDecimal price,
			Boolean inStock) throws Exception {
		ProductSearchReq req = new ProductSearchReq();
		
		req.setName(name);
	    req.setDescription(description);
	    req.setCategoryID(categoryID);
	    req.setPrice(price);
	    req.setInStock(inStock);
		    
	    return ProductMap.buildProductDto(
	    		productR.findAll(ProductSpecifications.search(req))
	    		);
	}

	@Override
	@Transactional
	public ProductDTO findById(Integer id) throws Exception {
		Product product = productR.findById(id)
		        .orElseThrow(() -> new EcommerceException("Prodotto non trovato"));

		    return ProductMap.buildProductDto(product);
	}

}
