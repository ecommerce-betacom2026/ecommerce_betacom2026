package com.ecommerce.dtos.input;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@ToString
public class OrderReq {

    @NotNull(groups = ValidationGroup.Update.class , message ="id not found")
    private Integer id;
   
    @NotNull(groups = {ValidationGroup.Create.class , ValidationGroup.Update.class} , message ="address null")
    private String address;




}
    