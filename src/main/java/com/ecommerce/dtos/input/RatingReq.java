package com.ecommerce.dtos.input;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class RatingReq {
	
	@NotNull(groups = {ValidationGroup.Create.class}, message = "Il campo productId è obbligatorio")
	private Integer productId;
	
	@NotNull(groups = {ValidationGroup.Create.class, ValidationGroup.Update.class}, message = "Inserisci la tua valutazione")
	@Min(value = 1, groups = {ValidationGroup.Create.class, ValidationGroup.Update.class})
	@Max(value = 5, groups = {ValidationGroup.Create.class, ValidationGroup.Update.class})
	private Integer stars;
	
	@Size(max = 1000, groups = {ValidationGroup.Create.class, ValidationGroup.Update.class})
	private String comment;
}
