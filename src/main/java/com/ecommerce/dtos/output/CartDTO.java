package com.ecommerce.dtos.output;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.ecommerce.enums.Roles;
import com.ecommerce.models.User;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@NoArgsConstructor
@Builder
@AllArgsConstructor
@ToString

public class CartDTO {
	
    private Integer id;

    
    private LocalDateTime createdAt;

    
    private LocalDateTime updatedAt;
    
   
    private User user;

}
