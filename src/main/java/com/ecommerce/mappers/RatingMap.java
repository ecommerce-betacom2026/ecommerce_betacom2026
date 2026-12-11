package com.ecommerce.mappers;

import java.util.List;

import com.ecommerce.dtos.output.RatingDTO;
import com.ecommerce.models.Rating;

public class RatingMap {
	public static RatingDTO buildRatingDto(Rating r) {
		return RatingDTO.builder()
				.id(r.getId())
				.comment(r.getComment())
				.stars(r.getStars())
				.productId(r.getProduct().getId())
				.productName(r.getProduct().getName())			
				.userId(r.getUser().getId())
				.userName(r.getUser().getUserName())
				
				.build();
	}
	
	public static List<RatingDTO> buildRatingDTO(List<Rating> r){
		return r.stream()
				.map(ra -> buildRatingDto(ra))
				.toList();
	}
}
