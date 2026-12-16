package com.ecommerce.services.implementations;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

import com.ecommerce.dtos.input.OrderReq;
import com.ecommerce.dtos.output.OrderDTO;
import com.ecommerce.enums.OrderStatus;
import com.ecommerce.exceptions.EcommerceException;
import com.ecommerce.mappers.OrderMap;
import com.ecommerce.models.Cart;
import com.ecommerce.models.CartItem;
import com.ecommerce.models.Order;
import com.ecommerce.models.OrderItem;
import com.ecommerce.models.Product;
import com.ecommerce.models.User;
import com.ecommerce.repositories.ICartRepository;
import com.ecommerce.repositories.IOrderRepository;
import com.ecommerce.repositories.IUserRepository;
import com.ecommerce.services.interfaces.IOrderServices;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RequiredArgsConstructor
@Service
public class OrderServiceImpl implements IOrderServices {
	
	private final IOrderRepository orderR;
	private final ICartRepository cartR;
	private final IUserRepository userR;

	@Transactional
	@Override
	public OrderDTO createOrder(OrderReq req, Integer userID) throws Exception {
		log.debug("create {} | {}", req, userID);

		User u = userR.findById(req.getUserID())
				.orElseThrow(() -> new EcommerceException("User not found"));

		// Recupera il carrello dell'utente 
		Cart cart = cartR.findById(u.getId())
				.orElseThrow(() -> new EcommerceException("Carrello non trovato"));

		if (cart.getCartItems() == null || cart.getCartItems().isEmpty()) {
			throw new EcommerceException("Ordine senza prodotti");
		}

		Order o = new Order();
		o.setUser(u);
		o.setStatus(OrderStatus.PENDING);
		o.setAddress(req.getAddress());
		o.setCreatedAt(LocalDateTime.now());
		if (o.getOrderItems() == null) {
			o.setOrderItems(new ArrayList<>());
		}

		BigDecimal total = BigDecimal.ZERO;
		for (CartItem ci : cart.getCartItems()) {
			Product p = ci.getProduct();
			if (p == null) {
				throw new EcommerceException("Product not found");
			}
			if (ci.getQuantity() == null || ci.getQuantity() <= 0) {
				throw new EcommerceException("Quantità non valida per il prodotto: " + p.getId());
			}

			BigDecimal unitPrice = p.getPrice();
			BigDecimal subtotal = unitPrice.multiply(BigDecimal.valueOf(ci.getQuantity()));

			OrderItem oi = new OrderItem();
			oi.setOrder(o);
			oi.setProduct(p);
			oi.setQuantity(ci.getQuantity());
			oi.setUnitPrice(unitPrice);
			o.getOrderItems().add(oi);

			total = total.add(subtotal);
		}

		o.setTotal(total);
		Order save = orderR.save(o);

		return OrderMap.buildOrderDto(save);
	}

	@Transactional
	@Override
	public List<OrderDTO> findMyOrders(Integer userID) throws Exception {
		
		if(userID == null) {
			throw new EcommerceException("user id non valido");
		} 
		
		List<Order> orders = orderR.findByUserId(userID);
		return OrderMap.buildOrderDto(orders);
		
	}

	@Transactional
	@Override
	public OrderDTO findById(Integer id) throws Exception {
		log.debug("findById {}", id);
		if (id == null) {
			throw new EcommerceException("Order id non valido");
		}

		Order o = orderR.findById(id)
				.orElseThrow(() -> new EcommerceException("Order not found with id: " + id));
		return OrderMap.buildOrderDto(o);
	}
	
	@Transactional
	@Override
	public List<OrderDTO> findAll() throws Exception {
		log.debug("findAll");
		return orderR.findAll().stream()
				.map(OrderMap::buildOrderDto)
				.toList();
	} 
	
	@Transactional
	@Override
	public OrderDTO updateStatus(Integer id, OrderStatus status) throws Exception {
		log.debug("updateStatus id={}, status={}", id, status);
		if (id == null) {
			throw new EcommerceException("Order id non valido");
		}
		if (status == null) {
			throw new EcommerceException("Stato ordine non valido");
		}

		Order o = orderR.findById(id)
				.orElseThrow(() -> new EcommerceException("Order not found with id: " + id));

		if (o.getStatus() == OrderStatus.CANCELLED) {
			throw new EcommerceException("Impossibile aggiornare un ordine annullato");
		}

		o.setStatus(status);
		Order updated = orderR.save(o);
		return OrderMap.buildOrderDto(updated);
	}

	@Transactional
	@Override
	public void cancelOrder(Integer id) throws Exception {
		log.debug("delete id={}", id);
		if (id == null) {
			throw new EcommerceException("Order id non valido");
		}

		Order o = orderR.findById(id)
				.orElseThrow(() -> new EcommerceException("Order not found with id: " + id));

		if (o.getStatus() != OrderStatus.PENDING) {
			throw new EcommerceException("Solo gli ordini in stato PENDING possono essere annullati");
		}

		o.setStatus(OrderStatus.CANCELLED);
		orderR.save(o);
	}



}


