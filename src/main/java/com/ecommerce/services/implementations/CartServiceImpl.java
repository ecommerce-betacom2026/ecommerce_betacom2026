package com.ecommerce.services.implementations;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ecommerce.dtos.input.CartItemReq;
import com.ecommerce.dtos.output.CartDTO;
import com.ecommerce.exceptions.EcommerceException;
import com.ecommerce.mappers.CartMap;
import com.ecommerce.models.Cart;
import com.ecommerce.models.CartItem;
import com.ecommerce.models.Product;
import com.ecommerce.models.User;
import com.ecommerce.repositories.ICartRepository;
import com.ecommerce.repositories.IProductRepository;
import com.ecommerce.repositories.IUserRepository;
import com.ecommerce.services.interfaces.ICartServices;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RequiredArgsConstructor
@Slf4j 
@Service
public class CartServiceImpl implements ICartServices{

	private final ICartRepository cartR;
	private final IUserRepository userR;
	private final IProductRepository productR;
	
	@Override
	@Transactional
	public CartDTO getMyCart(Integer userID) throws Exception {
		log.debug("get cart from user");
		
		return cartR.findByUserId(userID);
	}

	@Override
	@Transactional
	public CartDTO addProduct(CartItemReq request, Integer userID) throws Exception {
		log.debug("add product (id:{}) to cart", request.getProductID());
		//recupero carrello
		Cart cart = cartR.findById(request.getCartID())
				.orElseThrow(() -> new EcommerceException("Carrello non trovato"));
		
		if (! cart.getUser().getId().equals(userID)) throw new EcommerceException("Non puoi modificare il carrello");
		
		//recuperare prodotto che stiamo aggiungendo
		Product product = productR.findById(request.getProductID())
				.orElseThrow(() -> new EcommerceException("Prodotto non trovato"));
		
		//Controllo la quantità
		if (request.getQuantity() == null || request.getQuantity() <= 0) throw new EcommerceException("La quantità dev essere maggiore di 0");
		
		//Controllo stock
		if (product.getProductStock() < request.getQuantity()) throw new EcommerceException("Disponibilità insuffeciente");
		
		//Controllo prodotto se è gia presente nel carrello
		CartItem cartItem = cart.getCartItems().stream()
				.filter(item -> item.getProduct().getId().equals(product.getId()))
				.findFirst()
				.orElse(null);
		
		if (cartItem != null) { 
			
			//incremento la quantità del prodotto perchè gia presente
			int updQuantity = cartItem.getQuantity() + request.getQuantity();
			
			if (updQuantity > product.getProductStock()) throw new EcommerceException("Disponibilità insufficiente");
			
			cartItem.setQuantity(updQuantity);
		} else {
			//prodotto non (già) presente nel carrello
			CartItem newItem = new CartItem();
			
			newItem.setCart(cart);
			newItem.setProduct(product);
			newItem.setQuantity(request.getQuantity());
			
			cart.getCartItems().add(newItem);
		}
		
		//Aggiorno la data
		cart.setUpdatedAt(LocalDateTime.now());
		
		//Salvo il carrello
		cartR.save(cart);
		
		return CartMap.buildCartDto(cart);
		
	}

	@Override
	@Transactional
	public CartDTO updateQuantity(Integer productID, Integer quantity, Integer userID) throws Exception {
		if (productID == null || quantity == null) {
            throw new IllegalArgumentException("Parametri non validi");
        }
		User user = userR.findById(userID)
				.orElseThrow(() -> new EcommerceException("Utente non trovato"));
		
        Cart cart = user.getCart();

        CartItem item = cart.getCartItems().stream()
                .filter(i -> i.getProduct().getId().equals(productID))
                .findFirst()
                .orElseThrow(() -> new EntityNotFoundException("Prodotto non presente nel carrello"));

        if (quantity <= 0) {
            cart.getCartItems().remove(item);
        } else {
            Product product = item.getProduct();
            if (product.getProductStock() != null && product.getProductStock() < quantity) {
                throw new IllegalStateException("Quantità superiore alla disponibilità");
            }
            item.setQuantity(quantity);
        }
        
        Cart savedCart = cartR.save(cart);
        return CartMap.buildCartDto(savedCart);
	}

	@Override
	@Transactional
	public void removeProduct(Integer productID, Integer userID) throws Exception {
		if (productID == null) {
            throw new IllegalArgumentException("ID prodotto non valido");
        }
		User user = userR.findById(userID)
				.orElseThrow(() -> new EcommerceException("Utente non trovato"));
		
        Cart cart = user.getCart();

        boolean removed = cart.getCartItems().removeIf(item -> item.getProduct().getId().equals(productID));
        if (!removed) {
            throw new EntityNotFoundException("Prodotto non presente nel carrello");
        }
        
        cartR.save(cart);
	}

	@Override
	@Transactional
	public void clearCart(Integer userID) throws Exception {
		User user = userR.findById(userID)
				.orElseThrow(() -> new EcommerceException("Utente non trovato"));
		
        Cart cart = user.getCart();

        cart.getCartItems().clear();
        cartR.save(cart);
		
	}

}
