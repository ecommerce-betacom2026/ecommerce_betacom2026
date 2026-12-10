package com.ecommerce.dtos.output;
import java.time.LocalDateTime;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Getter
@Setter
@NoArgsConstructor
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
