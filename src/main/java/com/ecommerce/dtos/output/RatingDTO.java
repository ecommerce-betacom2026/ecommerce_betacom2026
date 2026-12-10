package com.ecommerce.dtos.output;
import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class RatingDTO {

	    private Integer id;
	    private Integer productId;
	    private String productName;
	    private Integer userId;
	    private String userName;
	    private Integer stars;
	    private String comment;
	    private LocalDateTime createdAt;
}
