package com.ecommerce.services.implementations;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;


import com.ecommerce.dtos.input.RatingReq;
import com.ecommerce.dtos.output.RatingDTO;
import com.ecommerce.exceptions.EcommerceException;
import com.ecommerce.mappers.RatingMap;
import com.ecommerce.models.Product;
import com.ecommerce.models.Rating;
import com.ecommerce.models.User;
import com.ecommerce.repositories.IProductRepository;
import com.ecommerce.repositories.IRatingRepository;
import com.ecommerce.repositories.IUserRepository;
import com.ecommerce.services.interfaces.IRatingServices;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class RatingServiceImpl implements IRatingServices {
	private final IRatingRepository ratR;
	private final IUserRepository    usR;
	private final IProductRepository    proR;
	
	
	

	@Transactional
	@Override
	public RatingDTO create(RatingReq req) throws Exception {
	    log.debug("create {}", req);

	    Product pr = proR.findById(req.getProductID())
	            .orElseThrow(() -> new EcommerceException("prodotto not found"));

	    Authentication authentication =
	            SecurityContextHolder.getContext().getAuthentication();

	    User us = usR.findByUserName(authentication.getName())
	            .orElseThrow(() -> new EcommerceException("utente not found"));

	    Rating rat = new Rating();

	    rat.setStars(req.getStars());
	    rat.setComment(req.getComment());
	    rat.setProduct(pr);
	    rat.setUser(us);
	    rat.setCreatedAt(LocalDateTime.now());

	    return RatingMap.buildRatingDto(ratR.save(rat));
	}
	
	@Transactional
    @Override
    public RatingDTO update(RatingReq req) throws Exception {
        log.debug("update {}", req);

        Rating rat = ratR.findById(req.getProductID())
                .orElseThrow(() -> new EcommerceException("rating not found"));

        if (req.getStars() != null)
            rat.setStars(req.getStars());

        if (req.getComment() != null)
            rat.setComment(req.getComment());

        return RatingMap.buildRatingDto(ratR.save(rat));
    }
	

	@Transactional
    @Override
    public void delete(Integer id) throws Exception {
        log.debug("delete {}", id);

        Rating rat = ratR.findById(id)
                .orElseThrow(() -> new EcommerceException("Valutazione non trovato"));

        ratR.delete(rat);

        log.debug("Valutazione cancellata");
    }

	@Override
    public List<RatingDTO> findByProduct(Integer productID) throws Exception {
        log.debug("findByProduct {}", productID);

        Product pr = proR.findById(productID)
                .orElseThrow(() -> new EcommerceException("prodotto not found"));

        List<Rating> ratings = ratR.findByProduct_Id(pr.getId());

        return RatingMap.buildRatingDTO(ratings);
    }


}
