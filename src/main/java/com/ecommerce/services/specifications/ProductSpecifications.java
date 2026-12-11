package com.ecommerce.services.specifications;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.jpa.domain.Specification;

import com.ecommerce.dtos.input.ProductReq;
import com.ecommerce.dtos.input.ProductSearchReq;
import com.ecommerce.models.Product;

import jakarta.persistence.criteria.Predicate;

public class ProductSpecifications {
	
	public static Specification<Product> search(ProductSearchReq req){
		
		return (root, query, cb) -> {
			List<Predicate> predicates = new ArrayList<Predicate>();
			
			if (req.getName() != null) {
				predicates.add(cb.like(
	                    cb.lower(root.get("name")),
	                    "%" + req.getName().toLowerCase() + "%"));
			}
			if (req.getDescription() != null) {
				predicates.add(cb.like(
	                    cb.lower(root.get("description")),
	                    "%" + req.getDescription().toLowerCase() + "%"));
			}
			if (req.getCategoryID() != null) {
				predicates.add(
						cb.equal(root.get("category").get("id"), req.getCategoryID()));
			}
			if (req.getPrice() != null) {
				predicates.add(
						cb.lessThanOrEqualTo(root.get("price"), req.getPrice())); 
			}
			if (req.getInStock() != null) {
				if(req.getInStock()) {
					//mostra solo i prodotti disponibili
					predicates.add(
							cb.greaterThan(root.get("productStock"), 0)
							);
				} else {
					//mostra solo i prodotti esauriti
					predicates.add(
							cb.equal(root.get("productStock"), 0)
							);
				}
			}
			return cb.and(predicates.toArray(new Predicate[0]));
		};
	}
	    
}
