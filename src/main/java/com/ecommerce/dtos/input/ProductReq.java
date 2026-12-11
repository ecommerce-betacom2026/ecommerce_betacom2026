package com.ecommerce.dtos.input;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@ToString
public class ProductReq {
	
	@NotNull(groups = ValidationGroup.Update.class)
	private Integer id;
	
	@NotBlank(groups = {ValidationGroup.Create.class, ValidationGroup.Update.class}, message = "Il campo nome è obbligatorio")
	@Size(max = 255, groups = {ValidationGroup.Create.class, ValidationGroup.Update.class}, message = "Il campo non puo' contenere più di 255 caratteri")
	private String name;
	
	@Size(max = 200, groups = {ValidationGroup.Create.class, ValidationGroup.Update.class}, message = "Il campo non puo' contenere più di 200 caratteri")
	private String description;
	
	@NotNull(groups = {ValidationGroup.Create.class, ValidationGroup.Update.class}, message = "Il campo prezzo non puo' essere null")
	@DecimalMin(value = "0.00", groups = {ValidationGroup.Create.class, ValidationGroup.Update.class})
	private BigDecimal price;
	
	@NotNull(groups = {ValidationGroup.Create.class, ValidationGroup.Update.class}, message = "Lo stock non puo' essere vuoto")
	@Min(value = 0, groups = {ValidationGroup.Create.class, ValidationGroup.Update.class})
	private Integer productStock;
	
	@NotNull(groups = {ValidationGroup.Create.class, ValidationGroup.Update.class}, message = "Il campo categoryId non puo' essere vuoto")
	private Integer categoryID;
}
