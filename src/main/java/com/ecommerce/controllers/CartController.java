package com.ecommerce.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.dtos.input.CartItemReq;
import com.ecommerce.dtos.input.ValidationGroup;
import com.ecommerce.dtos.output.CartDTO;
import com.ecommerce.services.interfaces.ICartServices;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping("rest/cart")
public class CartController {
	
	private final ICartServices cartS;
	
	@PostMapping("/user/addProduct")
	public ResponseEntity<CartDTO> addProduct(
			@AuthenticationPrincipal(expression = "claims['userID']") Long id,
			@RequestBody(required = true) @Validated(ValidationGroup.Create.class) CartItemReq req) throws Exception {

		 CartDTO cartDTO = cartS.addProduct(req, id.intValue());
         return ResponseEntity.status(HttpStatus.CREATED).body(cartDTO);
	}
	

	@GetMapping("/user/getMyCart")
	public ResponseEntity<Object> getMyCart(
			@AuthenticationPrincipal(expression = "claims['userID']") Long id) throws Exception {
		return ResponseEntity.ok(cartS.getMyCart(id.intValue()));
	}

	@PatchMapping("/user/updateQuantity")
	public ResponseEntity<CartDTO> updateQuantity(
			@AuthenticationPrincipal(expression = "claims['userID']") Long id,
			@RequestBody(required = true) @Validated(ValidationGroup.Update.class) CartItemReq req) throws Exception {

		 CartDTO cartDTO = cartS.updateQuantity(req.getProductID(), req.getQuantity(), id.intValue()); //chiede al servizio di cambiare la quantità di un prodotto nel carrello di quell'utente e restituisce il carrello aggiornato
         return ResponseEntity.status(HttpStatus.OK).body(cartDTO);
	
	}

	@DeleteMapping("/user/removeProduct/{productID}")
	public ResponseEntity<CartDTO> removeProduct(
			@AuthenticationPrincipal(expression = "claims['userID']") Long id,
			@PathVariable(required = true) Integer productID) throws Exception {

		  cartS.removeProduct(productID, id.intValue());
		    CartDTO cartDTO = cartS.getMyCart(id.intValue());
		    return ResponseEntity.status(HttpStatus.OK).body(cartDTO);
		}

	@DeleteMapping("/user/clear")
	public ResponseEntity<CartDTO> clearCart(
		        @AuthenticationPrincipal(expression = "claims['userID']") Long id) throws Exception {

		    cartS.clearCart(id.intValue());
		    CartDTO cartDTO = cartS.getMyCart(id.intValue());
		    return ResponseEntity.status(HttpStatus.OK).body(cartDTO);
		}
}
