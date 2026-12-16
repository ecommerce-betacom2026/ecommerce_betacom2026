package com.ecommerce.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.dtos.input.OrderReq;
import com.ecommerce.dtos.input.ValidationGroup;
import com.ecommerce.dtos.output.OrderDTO;
import com.ecommerce.dtos.output.ResponseDTO;
import com.ecommerce.enums.OrderStatus;
import com.ecommerce.services.interfaces.IOrderServices;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping("rest/order")
public class OrderController {

	private final IOrderServices orderS;
	
	//user
	
	@PostMapping("/user/create")
	public ResponseEntity<OrderDTO> createOrder(
			@AuthenticationPrincipal(expression = "claims['userID']") Long id,
			@RequestBody(required = true) @Validated(ValidationGroup.Create.class) OrderReq req) throws Exception {

		OrderDTO orderDTO = orderS.createOrder(req, id.intValue());
		return ResponseEntity.status(HttpStatus.CREATED).body(orderDTO);
	}

	@GetMapping("/user/list")
	public ResponseEntity<List<OrderDTO>> findMyOrders(
			@AuthenticationPrincipal(expression = "claims['userID']") Long id) throws Exception {

		return ResponseEntity.ok(orderS.findMyOrders(id.intValue()));
	}

	@GetMapping("/user/getById/{orderID}")
	public ResponseEntity<OrderDTO> findById(
			@AuthenticationPrincipal(expression = "claims['userID']") Long id,
			@PathVariable(required = true) Integer orderID) throws Exception {

		return ResponseEntity.ok(orderS.findById(orderID));
	}

	@PatchMapping("/user/cancel/{orderID}")
	public ResponseEntity<ResponseDTO> cancelOrder(
			@AuthenticationPrincipal(expression = "claims['userID']") Long id,
			@PathVariable(required = true) Integer orderID) throws Exception {

		orderS.cancelOrder(orderID);
		return ResponseEntity.ok(ResponseDTO.builder().msg("ordine cancellato").build());
	}

	//admin
	
	@GetMapping("/admin/list")
	public ResponseEntity<List<OrderDTO>> findAll() throws Exception {
		return ResponseEntity.ok(orderS.findAll());
	}

	@PatchMapping("/admin/updateStatus/{orderID}")
	public ResponseEntity<OrderDTO> updateStatus(
			@PathVariable(required = true) Integer orderID,
			@RequestParam(required = true) OrderStatus status) throws Exception {

		return ResponseEntity.ok(orderS.updateStatus(orderID, status));
	}
}
