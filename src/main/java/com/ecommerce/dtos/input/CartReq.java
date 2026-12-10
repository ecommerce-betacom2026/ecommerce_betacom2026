package com.ecommerce.dtos.input;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.ecommerce.models.User;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
@Getter
@Setter
@NoArgsConstructor
@ToString
public class CartReq {
	@NotNull(groups = ValidationGroup.Update.class , message = "Id non presente" )
	private Integer id;
	@NotNull(groups = ValidationGroup.Create.class , message = "Non creato" )
	private LocalDateTime createdAt;
	@NotNull(groups = ValidationGroup.Update.class , message = "Non aggiornato" )
    private LocalDateTime updatedAt;
	@NotNull(groups = {ValidationGroup.Create.class , ValidationGroup.Update.class} , message = "User null" )
    private Integer userID;

}
